# ONOS 2.7 (onosproject/onos:2.7-latest, pinned) + relay for the GNS3 web console
FROM onosproject/onos@sha256:ee324bcf56ed01497069143f83f1315fcf634b36f1ac3c589a8c54ccaf354813
COPY Relay.java start.sh /opt/relay/
RUN javac -encoding UTF-8 -d /opt/relay /opt/relay/Relay.java && chmod +x /opt/relay/start.sh
ENV ONOS_APPS=drivers,openflow,gui2
EXPOSE 8080
ENTRYPOINT ["/opt/relay/start.sh"]
CMD []
