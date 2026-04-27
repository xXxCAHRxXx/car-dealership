package ru.cahr;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.transaction.annotation.Transactional;
import ru.cahr.domain.car.*;
import ru.cahr.domain.orders.instock.InStockCarPurchaseOrder;
import ru.cahr.domain.orders.instock.states.RegisteredState;
import ru.cahr.domain.orders.testdrive.TestDrive;
import ru.cahr.domain.users.User;
import ru.cahr.infrastructure.persistence.jpa.*;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@Transactional
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
class JpaRepositoryIT extends BaseIT {

    static final UUID MODEL_BMW_ID = UUID.fromString("00000000-0000-0000-0002-000000000001");
    static final UUID CAR_1_ID = UUID.fromString("00000000-0000-0000-0003-000000000001");
    static final UUID CAR_2_ID = UUID.fromString("00000000-0000-0000-0003-000000000002");
    static final UUID STOCK_1_ID = UUID.fromString("00000000-0000-0000-0004-000000000001");
    static final UUID DETAIL_1_ID = UUID.fromString("00000000-0000-0000-0001-000000000001");
    static final UUID DETAIL_2_ID = UUID.fromString("00000000-0000-0000-0001-000000000002");
    static final UUID DETAIL_7_ID = UUID.fromString("00000000-0000-0000-0001-000000000007");

    @Autowired UserJpaRepository userJpaRepository;
    @Autowired DetailJpaRepository detailJpaRepository;
    @Autowired CarModelJpaRepository carModelJpaRepository;
    @Autowired CarJpaRepository carJpaRepository;
    @Autowired CarInStockJpaRepository carInStockJpaRepository;
    @Autowired TestDriveJpaRepository testDriveJpaRepository;
    @Autowired InStockCarPurchaseOrderJpaRepository inStockCarPurchaseOrderJpaRepository;

    @Test
    void user_findAll_returnsEmpty_noSeedUsers() {
        assertThat(userJpaRepository.findAll()).isEmpty();
    }

    @Test
    void user_save_and_findByKeycloakId() {
        User user = userJpaRepository.save(new User("test-keycloak-id"));
        assertThat(user.getId()).isNotNull();
        assertThat(userJpaRepository.findByKeycloakIdAndRemovedFalse("test-keycloak-id")).isPresent();
    }

    @Test
    void user_findByIdAndRemovedFalse_unknownIdReturnsEmpty() {
        assertThat(userJpaRepository.findByIdAndRemovedFalse(UUID.randomUUID())).isEmpty();
    }

    @Test
    void detail_findAllByRemovedFalse_returns7() {
        assertThat(detailJpaRepository.findAllByRemovedFalse()).hasSize(7);
    }

    @Test
    void detail_findByIdAndRemovedFalse_found() {
        Optional<Detail> detail = detailJpaRepository.findByIdAndRemovedFalse(DETAIL_1_ID);
        assertThat(detail).isPresent();
        assertThat(detail.get().getName()).isEqualTo("detail1");
        assertThat(detail.get().getPrice()).isEqualByComparingTo("50000.00");
    }

    @Test
    void detail_findAllByIdInAndRemovedFalse_returnsMatching() {
        List<Detail> details = detailJpaRepository.findAllByIdInAndRemovedFalse(List.of(DETAIL_1_ID, DETAIL_2_ID));
        assertThat(details).hasSize(2);
    }

    @Test
    void detail_save_persistsAndRetrievesById() {
        Detail newDetail = new Detail("testModel", "testName", new BigDecimal("12345.00"));
        Detail saved = detailJpaRepository.save(newDetail);

        assertThat(saved.getId()).isNotNull();
        Optional<Detail> found = detailJpaRepository.findByIdAndRemovedFalse(saved.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("testName");
    }

    @Test
    void detail_softDelete_findByIdReturnsEmpty() {
        Detail detail = detailJpaRepository.findByIdAndRemovedFalse(DETAIL_1_ID).orElseThrow();
        detail.setRemoved(true);
        detailJpaRepository.save(detail);

        assertThat(detailJpaRepository.findByIdAndRemovedFalse(DETAIL_1_ID)).isEmpty();
    }

    @Test
    void carModel_findAllByRemovedFalse_returns3() {
        assertThat(carModelJpaRepository.findAllByRemovedFalse()).hasSize(3);
    }

    @Test
    void carModel_findByIdAndRemovedFalse_bmwFound() {
        var carModel = carModelJpaRepository.findByIdAndRemovedFalse(MODEL_BMW_ID);
        assertThat(carModel).isPresent();
        assertThat(carModel.get().getBrand()).isEqualTo("BMW");
        assertThat(carModel.get().getModel()).isEqualTo("X5");
    }

    @Test
    void carModel_save_persistsNewModel() {
        CarModel model = new CarModel("Tesla", "Model3", Set.of(DETAIL_7_ID));
        CarModel saved = carModelJpaRepository.save(model);

        assertThat(saved.getId()).isNotNull();
        assertThat(carModelJpaRepository.findByIdAndRemovedFalse(saved.getId())).isPresent();
    }

    @Test
    void car_findAllByRemovedFalse_returns3() {
        assertThat(carJpaRepository.findAllByRemovedFalse()).hasSize(3);
    }

    @Test
    void car_findByIdAndRemovedFalse_found() {
        Optional<Car> car = carJpaRepository.findByIdAndRemovedFalse(CAR_1_ID);
        assertThat(car).isPresent();
        assertThat(car.get().getEngineFuel()).isEqualTo(EngineFuel.ELECTRICITY);
        assertThat(car.get().isAvailableOnTestDrive()).isFalse();
    }

    @Test
    void car_findByIdAndRemovedFalse_unknownIdReturnsEmpty() {
        assertThat(carJpaRepository.findByIdAndRemovedFalse(UUID.randomUUID())).isEmpty();
    }

    @Test
    void car_availableOnTestDrive_car2isTrue() {
        Car car = carJpaRepository.findByIdAndRemovedFalse(CAR_2_ID).orElseThrow();
        assertThat(car.isAvailableOnTestDrive()).isTrue();
        assertThat(car.getEngineFuel()).isEqualTo(EngineFuel.DIESEL);
    }

    @Test
    void carInStock_findAllByRemovedFalse_returns2() {
        assertThat(carInStockJpaRepository.findAllByRemovedFalse()).hasSize(2);
    }

    @Test
    void carInStock_findByIdAndRemovedFalse_quantityIs5() {
        CarInStock stock = carInStockJpaRepository.findByIdAndRemovedFalse(STOCK_1_ID).orElseThrow();
        assertThat(stock.getQuantity().getValue()).isEqualTo(5L);
    }

    @Test
    void testDrive_findAllByRemovedFalse_emptyOnFreshDb() {
        assertThat(testDriveJpaRepository.findAllByRemovedFalse()).isEmpty();
    }

    @Test
    void testDrive_saveAndRetrieve() {
        User client = userJpaRepository.save(new User("client-keycloak-id"));
        Car car = carJpaRepository.findByIdAndRemovedFalse(CAR_2_ID).orElseThrow();

        TestDrive td = new TestDrive(client, car, ZonedDateTime.now().plusDays(1));
        TestDrive saved = testDriveJpaRepository.save(td);

        assertThat(saved.getId()).isNotNull();
        assertThat(testDriveJpaRepository.findByIdAndRemovedFalse(saved.getId())).isPresent();
    }

    @Test
    void inStockOrder_saveAndRetrieve() {
        User client = userJpaRepository.save(new User("client-keycloak-id-2"));
        User manager = userJpaRepository.save(new User("manager-keycloak-id-2"));
        Car car = carJpaRepository.findByIdAndRemovedFalse(CAR_1_ID).orElseThrow();

        InStockCarPurchaseOrder order =
                new InStockCarPurchaseOrder(client, manager, car, new RegisteredState());
        InStockCarPurchaseOrder saved = inStockCarPurchaseOrderJpaRepository.save(order);

        assertThat(saved.getId()).isNotNull();
        assertThat(inStockCarPurchaseOrderJpaRepository.findByIdAndRemovedFalse(saved.getId())).isPresent();
    }
}