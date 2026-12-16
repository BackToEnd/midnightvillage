package com.backtoend.midnight_village.logging;

public class LoggingFormatter {
    private static final StackWalker STACK_WALKER = StackWalker.getInstance();
    private LoggingFormatter() { }

    // === Public Utility Methods === \\

    // === Private Helper Methods === \\
    private static StackWalker.StackFrame getCallerFrame() {
        return STACK_WALKER.walk(frames ->
                frames.filter(frame -> !ignoreFrame(frame))
                        .findFirst().orElseThrow()
        );
    }

    private static boolean ignoreFrame(StackWalker.StackFrame frame) {
        String className = formatClassName(frame.getClassName());
        String methodName = frame.getMethodName();
        return className.equals(AppLogger.class.getName());
    }

    private static String formatClassName(String className) {
        return (className.contains("."))
                ? className.substring(className.lastIndexOf('.') + 1)
                : className;
    }
}
