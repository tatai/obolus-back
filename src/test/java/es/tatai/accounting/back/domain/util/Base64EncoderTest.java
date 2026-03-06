package es.tatai.accounting.back.domain.util;

import es.tatai.accounting.back.domain.exception.Base64EncodingException;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Base64;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class Base64EncoderTest {

	@Nested
	class Encode {

		@InjectMocks
		private Base64Encoder encoder;

		@Mock
		private Base64.Encoder base64Encoder;

		@Test
		void given_input_then_encode_it() throws Base64EncodingException {
			this.encoder.encode("::data::".getBytes());

			verify(this.base64Encoder).encodeToString("::data::".getBytes());
		}

		@Test
		void given_input_when_it_has_been_encoded_then_return_it() throws Base64EncodingException {
			when(base64Encoder.encodeToString("::data::".getBytes())).thenReturn("::encoded-data::");

			String result = this.encoder.encode("::data::".getBytes());

			assertEquals("::encoded-data::", result);
		}

		@Test
		void given_input_when_encoding_throws_error_then_expect_error() {
			when(this.base64Encoder.encodeToString("::data::".getBytes())).thenThrow(IllegalArgumentException.class);

			assertThrows(Base64EncodingException.class, () -> this.encoder.encode("::data::".getBytes()));
		}
	}

	@Nested
	class Decode {

		@InjectMocks
		private Base64Encoder encoder;

		@Mock
		private Base64.Decoder base64Decoder;

		@Test
		void given_input_then_decode_it() throws Base64EncodingException {
			this.encoder.decode("::data::");

			verify(this.base64Decoder).decode("::data::");
		}

		@Test
		void given_input_when_it_has_been_decoded_then_return_it() throws Base64EncodingException {
			when(encoder.decode("::data::")).thenReturn("::decoded-string::".getBytes());

			byte[] result = this.encoder.decode("::data::");

			assertArrayEquals("::decoded-string::".getBytes(), result);
		}

		@Test
		void given_input_when_decoding_throws_error_then_expect_error() throws Base64EncodingException {
			when(this.encoder.decode("::data::")).thenThrow(IllegalArgumentException.class);

			assertThrows(Base64EncodingException.class, () -> this.encoder.decode("::data::"));
		}
	}

}


