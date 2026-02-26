package es.tatai.accounting.back.infrastructure.entity;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;

public class AccountEntityBuilder extends Builder<AccountEntity> {

	@Override
	public AccountEntity build(int seed) {
		return new AccountEntity()
			.setId(FakeUuid.uuid(seed))
			.setName("::name-" + seed + "::")
			.setCreatedAt(FakeClock.dateTime(seed));
	}

}
