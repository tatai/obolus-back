package es.tatai.accounting.back;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

class ArchitectureTest {

	private static JavaClasses allClasses;

	@BeforeAll
	static void beforeAll() {
		allClasses = new ClassFileImporter().importPackages("es.tatai.accounting.back");
	}

	@Test
	void given_application_class_then_use_it_in_application() {
		ArchRule rule = classes()
			.that().resideInAPackage("..application..")
			.should().onlyBeAccessed().byAnyPackage("..application..");

		rule.check(allClasses);
	}

	@Test
	void given_infrastructure_classes_then_use_them_in_application_or_infrastructure() {
		ArchRule rule = classes()
			.that().resideInAPackage("..infrastructure..")
			.should().onlyBeAccessed().byAnyPackage("..application..", "..infrastructure..")
			.allowEmptyShould(true);

		rule.check(allClasses);
	}

	@Test
	void given_controller_then_place_it_in_the_correct_layer() {
		ArchRule rule = classes()
			.that().haveNameMatching(".*Controller").and().resideOutsideOfPackage("..bean..")
			.should().resideInAPackage("..application..")
			.allowEmptyShould(true);

		rule.check(allClasses);
	}

	@Test
	void given_use_case_then_place_it_in_the_correct_layer() {
		ArchRule rule = classes()
			.that().haveNameMatching(".*UseCase").and().resideOutsideOfPackage("..bean..")
			.should().resideInAPackage("..domain..")
			.allowEmptyShould(true);

		rule.check(allClasses);
	}

	@Test
	void given_repository_interface_then_place_it_in_the_correct_layer() {
		ArchRule rule = classes()
			.that().haveNameMatching(".*Repository").and().resideOutsideOfPackage("..bean..").and().areInterfaces()
			.should().resideInAPackage("..domain..")
			.allowEmptyShould(true);

		rule.check(allClasses);
	}

	@Test
	void given_repository_implementation_then_place_them_in_the_correct_layer() {
		ArchRule rule = classes()
			.that().haveNameMatching(".*Repository").and().resideOutsideOfPackage("..bean..").and().areNotInterfaces()
			.should().resideInAPackage("..infrastructure..")
			.allowEmptyShould(true);

		rule.check(allClasses);
	}

	@Test
	void given_service_interface_then_place_it_in_the_correct_layer() {
		ArchRule rule = classes()
			.that().haveNameMatching(".*Service").and().resideOutsideOfPackage("..bean..").and().areInterfaces()
			.should().resideInAPackage("..domain..")
			.allowEmptyShould(true);

		rule.check(allClasses);
	}

	@Test
	void given_service_implementation_then_place_it_in_the_correct_layer() {
		ArchRule rule = classes()
			.that().haveNameMatching(".*Service").and().resideOutsideOfPackage("..bean..").and().areNotInterfaces()
			.should().resideInAPackage("..infrastructure..")
			.allowEmptyShould(true);

		rule.check(allClasses);
	}

}
