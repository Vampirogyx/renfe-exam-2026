package features.trains.domain;

public class AddTrainService {
    private final TrainRepository repository;

    public AddTrainService(TrainRepository repository) {
        this.repository = repository;
    }

    public void execute(Train train) {
        repository.addTrain(train);
    }

}
