package com.bookingservices.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "TRAINSERVICE", url = "http://localhost:8084/trainDetails")
public interface TrainClient {

	@GetMapping("get/{trainId}")
	Train getTrainById(@PathVariable String trainId);

	@GetMapping("/{trainId}/availability")
	int getAvailableSeats(@PathVariable String trainId);

	@PutMapping("/{trainId}/updateSeats")
	void updateSeats(@PathVariable String trainId, @RequestParam("seatsToBook") int seatsToBook);

}
