package murphy.springframework.spring6gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.zalando.logbook.HttpLogFormatter;
import org.zalando.logbook.Logbook;
import org.zalando.logbook.Sink;
import org.zalando.logbook.json.JsonHttpLogFormatter;
import org.zalando.logbook.logstash.LogstashLogbackSink;
import org.zalando.logbook.spring.webflux.LogbookWebFilter;

@Configuration
public class LogbookConfig {

	@Bean
	public Sink LogbookStash() {
		HttpLogFormatter formatter = new JsonHttpLogFormatter();
		LogstashLogbackSink sink = new LogstashLogbackSink(formatter);
		return sink;
	}
}
