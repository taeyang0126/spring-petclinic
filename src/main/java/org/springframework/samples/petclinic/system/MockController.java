package org.springframework.samples.petclinic.system;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.TimeUnit;

/**
 * <p>
 * MockController
 * </p>
 *
 * @author 伍磊
 */
@RestController
public class MockController {

	@GetMapping("/delay/{delaySeconds}")
	public String delay(@PathVariable("delaySeconds") double delaySeconds)
		throws InterruptedException {
		TimeUnit.MILLISECONDS.sleep((long) (delaySeconds * 1000L));
		return "delayed " + delaySeconds + " seconds";
	}


}
