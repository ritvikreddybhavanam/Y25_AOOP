package banking.behavioural;

public class DisputeCommand implements Command {

    private DisputeService service;

    public DisputeCommand(DisputeService service) {
        this.service = service;
    }

    @Override
    public void execute() {
        service.raiseDispute();
    }
}
