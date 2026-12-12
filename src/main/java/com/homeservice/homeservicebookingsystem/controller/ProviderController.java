package com.homeservice.homeservicebookingsystem.controller;

import java.math.BigDecimal;
import com.homeservice.homeservicebookingsystem.dao.ServiceProviderDAO;
import com.homeservice.homeservicebookingsystem.dao.ProviderServiceDAO;
import com.homeservice.homeservicebookingsystem.model.ServiceProvider;
import com.homeservice.homeservicebookingsystem.model.ProviderService;
import java.util.List;

public class ProviderController {

    private final ServiceProviderDAO providerDAO =
            new ServiceProviderDAO();

    private final ProviderServiceDAO providerServiceDAO =
            new ProviderServiceDAO();


public boolean registerProvider(
        ServiceProvider provider,
        int categoryId,
        BigDecimal price) {

    if (provider == null || categoryId <= 0 || price == null) {
        return false;
    }

    if (provider.getFullName() == null
            || provider.getFullName().trim().isEmpty()
            || provider.getPhone() == null
            || provider.getPhone().trim().isEmpty()
            || provider.getAddress() == null
            || provider.getAddress().trim().isEmpty()
            || price.compareTo(BigDecimal.ZERO) < 0) {

        return false;
    }

    // New registrations always start as PENDING.
    provider.setApprovalStatus("PENDING");

    return providerDAO.registerProviderWithService(
            provider,
            categoryId,
            price
    );
}


public List<ServiceProvider> getApprovedProviders() {

    return providerDAO.getApprovedProviders();
}

public List<ProviderService> getProviderServices(int providerId) {

    if (providerId <= 0) {
        return new java.util.ArrayList<>();
    }

    return providerServiceDAO.getServicesByProviderId(providerId);
}

public List<ServiceProvider> getPendingProviders() {

    return providerDAO.getPendingProviders();
}

public boolean approveProvider(int providerId) {

    if (providerId <= 0) {
        return false;
    }

    return providerDAO.approveProvider(providerId);
}

public boolean rejectProvider(int providerId) {

    if (providerId <= 0) {
        return false;
    }

    return providerDAO.rejectProvider(providerId);
}

public boolean deactivateProvider(int providerId) {

    if (providerId <= 0) {
        return false;
    }

    return providerDAO.deactivateProvider(providerId);
}

public boolean updateProvider(ServiceProvider provider) {

    if (provider == null
            || provider.getProviderId() <= 0
            || provider.getFullName() == null
            || provider.getFullName().trim().isEmpty()
            || provider.getPhone() == null
            || provider.getPhone().trim().isEmpty()
            || provider.getAddress() == null
            || provider.getAddress().trim().isEmpty()) {

        return false;
    }

    return providerDAO.updateProvider(provider);
}

public List<ServiceProvider> getAllProviders() {

    return providerDAO.getAllProviders();
}

public boolean deleteProvider(int providerId) {

    if (providerId <= 0) {
        return false;
    }

    return providerDAO.deleteProvider(providerId);
}

}
