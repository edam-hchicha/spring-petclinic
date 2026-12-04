package org.springframework.samples.petclinic.owner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class OwnerCustomTest {

	@Test
	void testOwnerDetails() {
		Owner owner = new Owner();
		owner.setFirstName("Edam");
		owner.setLastName("Hchicha");
		owner.setAddress("12 Rue de la Liberte");
		owner.setCity("Tunis");
		owner.setTelephone("22123456");

		assertEquals("Edam", owner.getFirstName());
		assertEquals("Tunis", owner.getCity());
		assertEquals("22123456", owner.getTelephone());
	}

}
