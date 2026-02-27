package es.tatai.accounting.back.infrastructure.repository;

import es.tatai.accounting.back.domain.model.Product;
import es.tatai.accounting.back.domain.model.ProductBuilder;
import es.tatai.accounting.back.infrastructure.entity.AccountEntity;
import es.tatai.accounting.back.infrastructure.entity.AccountEntityBuilder;
import es.tatai.accounting.back.infrastructure.entity.ProductEntity;
import es.tatai.accounting.back.infrastructure.entity.ProductEntityBuilder;
import es.tatai.tools.database_query.Repository;
import jakarta.persistence.Tuple;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LocalProductRepositoryTest {

	@InjectMocks
	private LocalProductRepository repository;

	@Mock
	private Repository<ProductEntity> productRepository;

	@Mock
	private ProductMapper productMapper;

	@Mock
	private Tuple tuple1;

	@Mock
	private Tuple tuple2;

	@Test
	void given_input_then_load_products() {
		this.repository.findAll();

		verify(this.productRepository).execute(any());
	}

	@Test
	void given_input_when_tuples_are_loaded_then_create_products() {
		when(this.productRepository.execute(any()))
			.thenReturn(Arrays.asList(this.tuple1, this.tuple2));
		when(this.tuple1.get(0, ProductEntity.class)).thenReturn(new ProductEntityBuilder().build(7));
		when(this.tuple1.get(1, AccountEntity.class)).thenReturn(new AccountEntityBuilder().build(7));
		when(this.tuple2.get(0, ProductEntity.class)).thenReturn(new ProductEntityBuilder().build(4));
		when(this.tuple2.get(1, AccountEntity.class)).thenReturn(new AccountEntityBuilder().build(4));

		this.repository.findAll();

		verify(this.productMapper).map(new ProductEntityBuilder().build(7), new AccountEntityBuilder().build(7));
		verify(this.productMapper).map(new ProductEntityBuilder().build(4), new AccountEntityBuilder().build(4));
	}

	@Test
	void given_products_then_return_them() {
		when(this.productRepository.execute(any()))
			.thenReturn(Arrays.asList(this.tuple1, this.tuple2));
		when(this.tuple1.get(0, ProductEntity.class)).thenReturn(new ProductEntityBuilder().build(7));
		when(this.tuple1.get(1, AccountEntity.class)).thenReturn(new AccountEntityBuilder().build(7));
		when(this.tuple2.get(0, ProductEntity.class)).thenReturn(new ProductEntityBuilder().build(4));
		when(this.tuple2.get(1, AccountEntity.class)).thenReturn(new AccountEntityBuilder().build(4));
		when(this.productMapper.map(any(), any()))
			.thenReturn(new ProductBuilder().build(8))
			.thenReturn(new ProductBuilder().build(5));

		List<Product> products = this.repository.findAll();

		assertEquals(
			Arrays.asList(
				new ProductBuilder().build(8),
				new ProductBuilder().build(5)
			),
			products
		);
	}

}

