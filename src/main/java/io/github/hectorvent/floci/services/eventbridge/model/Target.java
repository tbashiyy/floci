package io.github.hectorvent.floci.services.eventbridge.model;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public class Target {

    private String id;
    private String arn;
    private String input;
    private String inputPath;
    private String messageGroupId;

    public Target() {}

    public Target(String id, String arn, String input, String inputPath) {
        this(id, arn, input, inputPath, null);
    }

    public Target(String id, String arn, String input, String inputPath, String messageGroupId) {
        this.id = id;
        this.arn = arn;
        this.input = input;
        this.inputPath = inputPath;
        this.messageGroupId = messageGroupId;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getArn() { return arn; }
    public void setArn(String arn) { this.arn = arn; }

    public String getInput() { return input; }
    public void setInput(String input) { this.input = input; }

    public String getInputPath() { return inputPath; }
    public void setInputPath(String inputPath) { this.inputPath = inputPath; }

    public String getMessageGroupId() { return messageGroupId; }
    public void setMessageGroupId(String messageGroupId) { this.messageGroupId = messageGroupId; }
}
