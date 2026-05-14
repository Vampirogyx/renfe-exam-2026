package features.trains.domain;

import java.util.List;

public interface TrainRepository {
    void addTrain(Train train);
    List<Train> getAllTrains();
    void deleteTrain(int id);

}
