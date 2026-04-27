package ru.cahr.infrastructure.persistence.filters;

import org.springframework.data.jpa.domain.Specification;
import ru.cahr.presentation.requests.car.FilterQueryCarRequest;
import ru.cahr.domain.car.Car;
import ru.cahr.domain.car.EngineFuel;
import ru.cahr.domain.car.Steering;
import ru.cahr.domain.car.Transmission;

import java.math.BigDecimal;
import java.util.List;

public class CarSpecifications {
    public static Specification<Car> build(FilterQueryCarRequest query) {
        return Specification
                .where(notRemoved())
                .and(minPrice(query.minPrice()))
                .and(maxPrice(query.maxPrice()))
                .and(hasBrands(query.brands()))
                .and(hasModels(query.models()))
                .and(hasBodies(query.bodies()))
                .and(hasFuelTypes(query.fuelTypes()))
                .and(minEnginePower(query.minEnginePower()))
                .and(maxEnginePower(query.maxEnginePower()))
                .and(minEngineVolume(query.minEngineVolume()))
                .and(maxEngineVolume(query.maxEngineVolume()))
                .and(hasTransmissions(query.transmissions()))
                .and(hasSteerings(query.steerings()))
                .and(hasColors(query.colors()))
                .and(isAvailableOnTestDrive(query.isAvailableOnTestDrive()));
    }

    public static Specification<Car> notRemoved() {
        return (root, query, cb) -> cb.isFalse(root.get("removed"));
    }

    private static Specification<Car> minPrice(BigDecimal minPrice) {
        return (root, query, cb) -> minPrice == null ? null :
                cb.greaterThanOrEqualTo(root.get("basePrice"), minPrice);
    }

    private static Specification<Car> maxPrice(BigDecimal maxPrice) {
        return (root, query, cb) -> maxPrice == null ? null :
                cb.lessThanOrEqualTo(root.get("basePrice"), maxPrice);
    }

    private static Specification<Car> hasBrands(List<String> brands) {
        return (root, query, cb) -> brands == null ? null :
                root.get("model").get("brand").in(brands);
    }

    private static Specification<Car> hasModels(List<String> models) {
        return (root, query, cb) -> models == null ? null :
                root.get("model").get("model").in(models);
    }

    private static Specification<Car> hasBodies(List<String> bodies) {
        return (root, query, cb) -> bodies == null ? null :
                root.get("body").in(bodies);
    }

    private static Specification<Car> hasFuelTypes(List<EngineFuel> fuels) {
        return (root, query, cb) -> fuels == null ? null :
                root.get("engineFuel").in(fuels);
    }
    private static Specification<Car> minEnginePower(Integer minEnginePower) {
        return (root, query, cb) -> minEnginePower == null ? null :
                cb.greaterThanOrEqualTo(root.get("enginePower"), minEnginePower);
    }

    private static Specification<Car> maxEnginePower(Integer maxEnginePower) {
        return (root, query, cb) -> maxEnginePower == null ? null :
                cb.lessThanOrEqualTo(root.get("enginePower"), maxEnginePower);
    }

    private static Specification<Car> minEngineVolume(Double minEngineVolume) {
        return (root, query, cb) -> minEngineVolume == null ? null :
                cb.greaterThanOrEqualTo(root.get("engineVolume"), minEngineVolume);
    }

    private static Specification<Car> maxEngineVolume(Double maxEngineVolume) {
        return (root, query, cb) -> maxEngineVolume == null ? null :
                cb.lessThanOrEqualTo(root.get("engineVolume"), maxEngineVolume);
    }

    private static Specification<Car> hasTransmissions(List<Transmission> transmissions) {
        return (root, query, cb) -> transmissions == null ? null :
                root.get("transmission").in(transmissions);
    }

    private static Specification<Car> hasSteerings(List<Steering> steerings) {
        return (root, query, cb) -> steerings == null ? null :
                root.get("steering").in(steerings);
    }

    private static Specification<Car> hasColors(List<String> colors) {
        return (root, query, cb) -> colors == null ? null :
                root.get("color").in(colors);
    }

    private static Specification<Car> isAvailableOnTestDrive(Boolean isAvailable) {
        return (root, query, cb) -> isAvailable == null ? null :
                cb.equal(root.get("isAvailableOnTestDrive"), isAvailable);
    }
}
