
package com.cfs.BookMyShowBE.service;

import com.cfs.BookMyShowBE.entity.Payment;
import com.cfs.BookMyShowBE.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

    @Service
    public class PaymentService {

        private final PaymentRepository paymentRepository;

        public PaymentService(PaymentRepository paymentRepository) {
            this.paymentRepository = paymentRepository;
        }

        // 1. Create Payment
        public Payment createPayment(Payment payment) {
            return paymentRepository.save(payment);
        }

        // 2. Get Payment By ID
        public Optional<Payment> getPaymentById(Long id) {
            return paymentRepository.findById(id);
        }

        // 3. Get All Payments
        public List<Payment> getAllPayments() {
            return paymentRepository.findAll();
        }

        // 4. Get Payment By Booking ID
        public Optional<Payment> getPaymentByBookingId(Long bookingId) {
            return paymentRepository.findByBookingId(bookingId);
        }

        // 5. Get Payments By Status
        public List<Payment> getPaymentsByStatus(String paymentStatus) {
            return paymentRepository.findByPaymentStatusIgnoreCase((paymentStatus));
        }

        // 6. Get Payment By Transaction ID
        public Optional<Payment> getPaymentByTransactionId(String transactionId) {
            return paymentRepository.findByTransactionId(transactionId);
        }

        // 7. Update Payment
        public Payment updatePayment(Long id, Payment updatedPayment) {
            Payment existingPayment = paymentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Payment not found"));

            existingPayment.setBooking(updatedPayment.getBooking());
            existingPayment.setAmount(updatedPayment.getAmount());
            existingPayment.setPaymentMethod(updatedPayment.getPaymentMethod());
            existingPayment.setPaymentStatus(updatedPayment.getPaymentStatus());
            existingPayment.setTransactionId(updatedPayment.getTransactionId());

            return paymentRepository.save(existingPayment);
        }

        // 8. Delete Payment
        public void deletePayment(Long id) {
            Payment payment = paymentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Payment not found"));

            paymentRepository.delete(payment);
        }
    }


