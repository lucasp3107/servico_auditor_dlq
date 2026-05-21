package com.servico_auditor_dlq.listener;

import com.servico_auditor_dlq.service.AuditoriaService;
import io.awspring.cloud.sqs.annotation.SqsListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DlqListener {

    private static final Logger log = LoggerFactory.getLogger(DlqListener.class);

    private final AuditoriaService auditoriaService;

    @Value("${queue.dlq-name}")
    private String dlqName;

    public DlqListener(AuditoriaService auditoriaService) {
        this.auditoriaService = auditoriaService;
    }

    @SqsListener(value = "${queue.dlq-name}")
    public void receberDaDlq(String payload) {
        log.info("Mensagem recebida da DLQ. Iniciando processo de auditoria...");
        auditoriaService.processarMensagemFalha(payload, dlqName);
        log.info("Mensagem processada e salva no banco de dados de auditoria com sucesso.");
    }
}
