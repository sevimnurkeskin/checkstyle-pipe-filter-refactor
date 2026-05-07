
package com.puppycrawl.tools.checkstyle.architecture.pipeline;

public interface PipelineFilter<I, O> {
    O process(I input);
}