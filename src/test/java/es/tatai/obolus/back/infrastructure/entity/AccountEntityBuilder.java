package es.tatai.obolus.back.infrastructure.entity;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

public class AccountEntityBuilder extends Builder<AccountEntity> {

	@Override
	public AccountEntity build(int seed) {
		return new AccountEntity()
			.setId(FakeUuid.uuid(seed))
			.setName("::name-" + seed + "::")
			.setCreatedAt(FakeClock.dateTime(seed));
	}

}
