package es.tatai.accounting.back.domain.model;

import es.tatai.accounting.back.Builder;
import es.tatai.accounting.back.FakeClock;
import es.tatai.accounting.back.FakeUuid;

public class AccountBuilder extends Builder<Account> {

	@Override
	public Account build(int seed) {
		return new Account(
			FakeUuid.uuid(seed),
			"::name-" + seed + "::",
			FakeClock.dateTime(seed)
		);
	}

}

