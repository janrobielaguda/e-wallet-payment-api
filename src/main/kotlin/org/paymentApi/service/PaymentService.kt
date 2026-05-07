package org.paymentApi.service

import io.smallrye.mutiny.Uni
import jakarta.enterprise.context.ApplicationScoped
import org.paymentApi.model.MayaCreateReqPayload
import org.paymentApi.model.SuccessResp

@ApplicationScoped
interface PaymentService {
    fun pay(payload: MayaCreateReqPayload): Uni<SuccessResp>
    fun getPayment(checkoutId: String): Uni<SuccessResp>
}