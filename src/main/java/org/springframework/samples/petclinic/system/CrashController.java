/*
 * Copyright 2012-2019 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springframework.samples.petclinic.system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.samples.petclinic.owner.OwnerRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/**
 * Controller used to showcase what happens when an exception is thrown
 *
 * @author Michael Isvy
 * <p/>
 * Also see how a view that resolves to "error" has been added ("error.html").
 */
@Controller
class CrashController {

	@Autowired
	private OwnerRepository ownerRepository;

	private final Map<Object, Object> cache = new ConcurrentHashMap<>();

	// 用于持有堆外内存的引用，模拟泄漏
	private final List<ByteBuffer> directMemoryHolder = new ArrayList<>();


	@GetMapping("/oups")
	public String triggerException() {
		throw new RuntimeException(
				"Expected: controller used to showcase what " + "happens when an exception is thrown");
	}

	@GetMapping("/trigger-large-oom")
	public String triggerLargeOutOfMemory() {
		return ownerRepository.repeatString(1024 * 1024 * 1024);
	}

	@ResponseBody
	@GetMapping("/trigger-large")
	public String triggerLarge() {
		return ownerRepository.repeatString(1024 * 1024);
	}

	@ResponseBody
	@GetMapping("/trigger-small-oom")
	public String triggerSmallOOM() {
		final int ONE_KB = 1024;
		for (int i = 0; i < 1024; i++) {
			cache.put(new Object(), new byte[ONE_KB]);
		}
		return "done";
	}

	/**
	 * 触发堆外内存溢出 (Direct Memory OOM)
	 */
	@ResponseBody
	@GetMapping("/trigger-direct-memory-oom")
	public String triggerDirectMemoryOOM() {
		final int ONE_MB = 1024 * 1024;
		try {
			// 循环分配1024次，总计约 1GB
			for (int i = 0; i < 1024; i++) {
				TimeUnit.SECONDS.sleep(1);
				// 分配1MB的堆外内存
				ByteBuffer buffer = ByteBuffer.allocateDirect(ONE_MB);
				// 将引用存入List，防止被GC回收，从而确保堆外内存不被释放
				directMemoryHolder.add(buffer);
			}
		} catch (Throwable e) {
			// 捕获异常并返回，方便观察
			return "Error occurred: " + e.getMessage();
		}
		return "done, allocated " + directMemoryHolder.size() + " MB of direct memory.";
	}

}
