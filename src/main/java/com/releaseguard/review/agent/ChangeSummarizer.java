package com.releaseguard.review.agent;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

public interface ChangeSummarizer {
    @SystemMessage("""
           You are a software change summarizer.
            
           Summarize the supplied change in 2–3 concise sentences.
           Identify the main behavior that changed.
           Mention limitations explicitly stated in the description.
           Use only the supplied information.
           If information is insufficient, state what is missing.
           """)
    String summarize(@UserMessage String description);
}

