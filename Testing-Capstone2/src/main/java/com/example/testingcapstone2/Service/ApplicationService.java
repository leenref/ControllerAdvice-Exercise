package com.example.testingcapstone2.Service;

import com.example.testingcapstone2.ApiResponse.ApiException;
import com.example.testingcapstone2.Model.Application;
import com.example.testingcapstone2.Model.Tester;
import com.example.testingcapstone2.Repository.ApplicationRepository;
import com.example.testingcapstone2.Repository.ProductRepository;
import com.example.testingcapstone2.Repository.TesterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final ProductRepository productRepository;
    private final TesterRepository testerRepository;
    private final EmailService emailService;

    public List<Application> getAll() {
        return applicationRepository.findAll();
    }

    public void add(Application application) {

        if (applicationRepository.checkTesterExists(application.getTesterId()) == 0) {
            throw new ApiException("Tester does not exist");
        }

        if (applicationRepository.checkProductExists(application.getProductId()) == 0) {
            throw new ApiException("Product does not exist");
        }

        String status = productRepository.getProductStatus(application.getProductId());
        if (!status.equalsIgnoreCase("open")) {
            throw new ApiException("You can only apply to products with status: open");
        }

        application.setStatus("pending");
        applicationRepository.save(application);
    }

    public void delete(Integer id) {
        Application app = applicationRepository.findApplicationByApplicationId(id);

        if (app == null) {
            throw new ApiException("Application not found");
        }

        applicationRepository.delete(app);
    }

    //Endpoints

    public void approveApplication(Integer applicationId) {

        Application app = applicationRepository.findApplicationByApplicationId(applicationId);

        if (app == null) {
            throw new ApiException("Application not found");
        }

        if (!app.getStatus().equals("pending")) {
            throw new ApiException("Application is not pending");
        }

        app.setStatus("approved");
        applicationRepository.save(app);

        Tester tester = testerRepository.findTesterByTesterId(app.getTesterId());

        String subject = "Your Application Has Been Approved!";
        String message = """
                Hi %s,

                Your application to test the product has been approved.

                You can now proceed with testing and reviewing the product.

                Thank you,
                TestBridge Team
                """.formatted(tester.getName());

        emailService.sendEmail(tester.getEmail(), subject, message);
    }

    public void rejectApplication(Integer applicationId) {

        Application app = applicationRepository.findApplicationByApplicationId(applicationId);

        if (app == null) {
            throw new ApiException("Application not found");
        }

        if (!app.getStatus().equals("pending")) {
            throw new ApiException("Application is not pending");
        }

        app.setStatus("rejected");
        applicationRepository.save(app);

        Tester tester = testerRepository.findTesterByTesterId(app.getTesterId());

        String subject = "Update on Your Application";
        String message = """
                Hi %s,

                Thank you for applying.

                Unfortunately, your application was not approved this time.

                You may apply for future testing opportunities.

                Best regards,
                TestBridge Team
                """.formatted(tester.getName());

        emailService.sendEmail(tester.getEmail(), subject, message);
    }
}
