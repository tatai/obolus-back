package es.tatai.accounting.back.domain.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Sha256HasherTest {

	@Test
	void given_text_then_return_sha256_hex() {
		assertEquals(
			"f76488201cfc48b3731597b6daada0fc60f9638252fa0672005f31d837864661",
			new Sha256Hasher().hash("::text::")
		);
	}

}
