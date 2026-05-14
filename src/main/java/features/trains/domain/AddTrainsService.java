package features.trains.domain;

public class AddTrainsService {
    private final TrainRepository repository;

    public AddTrainsService(TrainRepository repository) {
        this.repository = repository;
    }

    public void execute(Train train) {
        repository.addTrain(train);
    }

}
