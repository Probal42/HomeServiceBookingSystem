package com.homeservice.homeservicebookingsystem.controller;

import com.homeservice.homeservicebookingsystem.dao.ProviderServiceDAO;
import com.homeservice.homeservicebookingsystem.model.ProviderService;

import java.math.BigDecimal;
import java.util.List;

public class ProviderServiceController {

    private final ProviderServiceDAO providerServiceDAO =
            new ProviderServiceDAO();

public boolean addProviderService(ProviderService providerService) {

    if (providerService == null
            || providerService.getProviderId() <= 0
            || providerService.getCategoryId() <= 0
            || providerService.getPrice() == null
            || providerService.getPrice().compareTo(
                    BigDecimal.ZERO) < 0) {

        return false;
    }

    return providerServiceDAO.addProviderService(providerService);
}

public List<ProviderService> getServicesByProviderId(int providerId) {

    if (providerId <= 0) {
        return new java.util.ArrayList<>();
    }

    return providerServiceDAO.getServicesByProviderId(providerId);
}

public List<ProviderService> getAllProviderServices() {

    return providerServiceDAO.getAllProviderServices();
}

public List<ProviderService> getServicesByCategoryId(int categoryId) {

    if (categoryId <= 0) {
        return new java.util.ArrayList<>();
    }

    return providerServiceDAO.getServicesByCategoryId(categoryId);
}

public boolean updateProviderServicePrice(
        int providerServiceId, BigDecimal newPrice) {

    if (providerServiceId <= 0
            || newPrice == null
            || newPrice.compareTo(BigDecimal.ZERO) < 0) {

        return false;
    }

    return providerServiceDAO.updateProviderServicePrice(
            providerServiceId, newPrice);
}

public boolean deleteProviderService(int providerServiceId) {

    if (providerServiceId <= 0) {
        return false;
    }

    return providerServiceDAO.deleteProviderService(providerServiceId);
}
public ProviderService getProviderServiceById(int providerServiceId) {

    if (providerServiceId <= 0) {
        return null;
    }

    return providerServiceDAO.getProviderServiceById(
            providerServiceId
    );
}
}
