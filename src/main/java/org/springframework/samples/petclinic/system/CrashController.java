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

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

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
		for (int i = 0; i < 10240; i++) {
			cache.put(new Object(), new Object());
		}
		return "done";
	}

}
