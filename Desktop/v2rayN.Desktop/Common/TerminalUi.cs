namespace v2rayN.Desktop.Common;

internal static class TerminalUi
{
    public static bool IsRightToLeft =>
        Thread.CurrentThread.CurrentUICulture.TwoLetterISOLanguageName.Equals("fa", StringComparison.OrdinalIgnoreCase);

    public static void ApplyFlowDirection(Window window)
    {
        window.FlowDirection = IsRightToLeft ? FlowDirection.RightToLeft : FlowDirection.LeftToRight;
    }
}
