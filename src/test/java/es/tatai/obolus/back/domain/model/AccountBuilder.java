package es.tatai.obolus.back.domain.model;

import es.tatai.obolus.back.Builder;
import es.tatai.obolus.back.FakeClock;
import es.tatai.obolus.back.FakeUuid;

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

