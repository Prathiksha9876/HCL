public class OrderService {
    private final OrderValidator validator;
    private final OrderRepository repository;
    private final EmailService emailService;

    public OrderService(OrderValidator validator,
                        OrderRepository repository,
                        EmailService emailService) {
        this.validator = validator;
        this.repository = repository;
        this.emailService = emailService;
    }

    public void placeOrder(Order order) {
        validator.validate(order);
        repository.save(order);
        emailService.sendConfirmation(order.getCustomerEmail());
    }
}
