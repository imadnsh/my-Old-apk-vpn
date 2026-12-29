.class public Lcom/reactnativecommunity/webview/RNCWebViewManager;
.super Lcom/facebook/react/uimanager/ViewGroupManager;
.source "SourceFile"

# interfaces
.implements Lvw1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/ViewGroupManager<",
        "LAw1;",
        ">;",
        "Lvw1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008 \n\u0002\u0010\u0006\n\u0002\u0008&\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008\u0017\u0018\u0000 \u00a4\u00012\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00020\u0003:\u0002\u00a5\u0001B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0014\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000cH\u0014\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001d\u0010\u0011\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0011\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008\u001c\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008\u001d\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008\u001e\u0010\u001aJ!\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u0008\u001f\u0010 J!\u0010!\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u0008!\u0010 J!\u0010#\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\"H\u0017\u00a2\u0006\u0004\u0008#\u0010$J\u001f\u0010%\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008%\u0010\u001aJ!\u0010&\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u0008&\u0010 J\u001f\u0010\'\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008\'\u0010\u001aJ!\u0010(\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u0008(\u0010 J\u001f\u0010)\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008)\u0010\u001aJ\u001f\u0010*\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008*\u0010\u001aJ\u001f\u0010+\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008+\u0010\u001aJ\u001f\u0010,\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008,\u0010\u001aJ!\u0010-\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u0008-\u0010 J!\u0010.\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u0008.\u0010 J\u001f\u0010/\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008/\u0010\u001aJ\u001f\u00100\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u00080\u0010\u001aJ!\u00101\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u00081\u0010 J\u001f\u00102\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u00082\u0010\u001aJ\u001f\u00103\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u00083\u0010\u001aJ!\u00104\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u00084\u0010 J\u001f\u00105\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u00085\u0010\u001aJ\u001f\u00106\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u00086\u0010\u001aJ!\u00108\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u000107H\u0017\u00a2\u0006\u0004\u00088\u00109J!\u0010:\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u000107H\u0017\u00a2\u0006\u0004\u0008:\u00109J\u001f\u0010;\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008;\u0010\u001aJ!\u0010<\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u0008<\u0010 J\u001f\u0010>\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020=H\u0017\u00a2\u0006\u0004\u0008>\u0010?J!\u0010@\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u0008@\u0010 J\u001f\u0010A\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008A\u0010\u001aJ!\u0010B\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u0008B\u0010 J\u001f\u0010C\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008C\u0010\u001aJ\u001f\u0010D\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008D\u0010\u001aJ\u001f\u0010E\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008E\u0010\u001aJ\u001f\u0010F\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008F\u0010\u001aJ\u001f\u0010G\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008G\u0010\u001aJ\u001f\u0010H\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008H\u0010\u001aJ\u001f\u0010I\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008I\u0010\u001aJ!\u0010J\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\"H\u0017\u00a2\u0006\u0004\u0008J\u0010$J\u001f\u0010K\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020=H\u0017\u00a2\u0006\u0004\u0008K\u0010?J\u001f\u0010L\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008L\u0010\u001aJ\u001f\u0010M\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008M\u0010\u001aJ\u001f\u0010N\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0017\u00a2\u0006\u0004\u0008N\u0010\u001aJ!\u0010O\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0017\u00a2\u0006\u0004\u0008O\u0010 J!\u0010P\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008P\u0010 J\u001f\u0010Q\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008Q\u0010\u001aJ\u001f\u0010R\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008R\u0010\u001aJ\u001f\u0010S\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008S\u0010\u001aJ\u001f\u0010T\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008T\u0010\u001aJ\u001f\u0010U\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008U\u0010\u001aJ\u001f\u0010V\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008V\u0010\u001aJ\u001f\u0010W\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008W\u0010\u001aJ\u001f\u0010X\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008X\u0010\u001aJ\u001f\u0010Y\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008Y\u0010\u001aJ!\u0010Z\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\"H\u0016\u00a2\u0006\u0004\u0008Z\u0010$J!\u0010[\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008[\u0010 J!\u0010\\\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\\\u0010 J!\u0010]\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u000107H\u0016\u00a2\u0006\u0004\u0008]\u00109J\u001f\u0010_\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020^H\u0016\u00a2\u0006\u0004\u0008_\u0010`J\u001f\u0010a\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008a\u0010\u001aJ\u001f\u0010b\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008b\u0010\u001aJ\u001f\u0010c\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008c\u0010\u001aJ\u001f\u0010d\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008d\u0010\u001aJ\u001f\u0010e\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008e\u0010\u001aJ\u001f\u0010f\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008f\u0010\u001aJ\u001f\u0010g\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008g\u0010\u001aJ\u001f\u0010h\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008h\u0010\u001aJ!\u0010i\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008i\u0010 J\u001f\u0010j\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008j\u0010\u001aJ\u001f\u0010k\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008k\u0010\u001aJ\u001f\u0010l\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008l\u0010\u001aJ\u001f\u0010m\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008m\u0010\u001aJ\u001f\u0010n\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008n\u0010\u001aJ\u001f\u0010o\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008o\u0010\u001aJ!\u0010p\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008p\u0010 J\u001f\u0010q\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008q\u0010\u001aJ\u0017\u0010r\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008r\u0010sJ\u0017\u0010t\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008t\u0010sJ\u0017\u0010u\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008u\u0010sJ\u0017\u0010v\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008v\u0010sJ\u001f\u0010x\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010w\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008x\u0010 J\u0017\u0010y\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008y\u0010sJ\u001f\u0010{\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010z\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008{\u0010 J\u001f\u0010}\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010|\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008}\u0010 J\u0017\u0010~\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008~\u0010sJ!\u0010\u0080\u0001\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u007f\u001a\u00020\u0016H\u0016\u00a2\u0006\u0005\u0008\u0080\u0001\u0010\u001aJ\u0019\u0010\u0081\u0001\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0016\u00a2\u0006\u0005\u0008\u0081\u0001\u0010sJ#\u0010\u0083\u0001\u001a\u00020\u00182\u0007\u0010\u0082\u0001\u001a\u00020\u000c2\u0006\u0010\u0015\u001a\u00020\u0002H\u0014\u00a2\u0006\u0006\u0008\u0083\u0001\u0010\u0084\u0001J\"\u0010\u0087\u0001\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0005\u0012\u00030\u0086\u0001\u0018\u00010\u0085\u0001H\u0016\u00a2\u0006\u0006\u0008\u0087\u0001\u0010\u0088\u0001J\u0019\u0010\u0089\u0001\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0014\u00a2\u0006\u0005\u0008\u0089\u0001\u0010sJ\u0019\u0010\u008a\u0001\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0002H\u0016\u00a2\u0006\u0005\u0008\u008a\u0001\u0010sJ\u001a\u0010\u008b\u0001\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u000eH\u0002\u00a2\u0006\u0006\u0008\u008b\u0001\u0010\u008c\u0001J\u001a\u0010\u008e\u0001\u001a\u00020\u00182\u0007\u0010\u008d\u0001\u001a\u00020\u0002H\u0002\u00a2\u0006\u0005\u0008\u008e\u0001\u0010sJ\u0013\u0010\u008f\u0001\u001a\u0004\u0018\u00010\tH\u0002\u00a2\u0006\u0005\u0008\u008f\u0001\u0010\u000bJ\u0013\u0010\u0090\u0001\u001a\u0004\u0018\u00010\tH\u0002\u00a2\u0006\u0005\u0008\u0090\u0001\u0010\u000bJ%\u0010\u0092\u0001\u001a\u00020\u00182\u0007\u0010\u008d\u0001\u001a\u00020\u00022\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\"H\u0002\u00a2\u0006\u0005\u0008\u0092\u0001\u0010$R\u0017\u0010\u0093\u0001\u001a\u00020\t8\u0002X\u0082D\u00a2\u0006\u0008\n\u0006\u0008\u0093\u0001\u0010\u0094\u0001R\u001d\u0010\u0095\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0095\u0001\u0010\u0096\u0001R\u001a\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0098\u0001\u0010\u0099\u0001R\u0019\u0010\u009a\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009a\u0001\u0010\u009b\u0001R\u0019\u0010\u009c\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009c\u0001\u0010\u009b\u0001R\u001b\u0010\u009d\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009d\u0001\u0010\u0094\u0001R\u001b\u0010\u009e\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009e\u0001\u0010\u0094\u0001R\u0019\u0010\u009f\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009f\u0001\u0010\u009b\u0001R\u001b\u0010\u00a0\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001R\u001b\u0010\u00a2\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a2\u0001\u0010\u0094\u0001R\u001b\u0010\u00a3\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a3\u0001\u0010\u0094\u0001\u00a8\u0006\u00a6\u0001"
    }
    d2 = {
        "Lcom/reactnativecommunity/webview/RNCWebViewManager;",
        "Lcom/facebook/react/uimanager/ViewGroupManager;",
        "LAw1;",
        "Lvw1;",
        "<init>",
        "()V",
        "LUn2;",
        "getDelegate",
        "()LUn2;",
        "",
        "getName",
        "()Ljava/lang/String;",
        "LS92;",
        "context",
        "Lpw1;",
        "createRNCWebViewInstance",
        "(LS92;)Lpw1;",
        "createViewInstance",
        "(LS92;)LAw1;",
        "webView",
        "(LS92;Lpw1;)LAw1;",
        "view",
        "",
        "value",
        "LTi2;",
        "setAllowFileAccess",
        "(LAw1;Z)V",
        "setAllowFileAccessFromFileURLs",
        "setAllowUniversalAccessFromFileURLs",
        "setAllowsFullscreenVideo",
        "setAllowsProtectedMedia",
        "setAndroidLayerType",
        "(LAw1;Ljava/lang/String;)V",
        "setApplicationNameForUserAgent",
        "Lcom/facebook/react/bridge/ReadableMap;",
        "setBasicAuthCredential",
        "(LAw1;Lcom/facebook/react/bridge/ReadableMap;)V",
        "setCacheEnabled",
        "setCacheMode",
        "setDomStorageEnabled",
        "setDownloadingMessage",
        "setForceDarkOn",
        "setGeolocationEnabled",
        "setHasOnScroll",
        "setIncognito",
        "setInjectedJavaScript",
        "setInjectedJavaScriptBeforeContentLoaded",
        "setInjectedJavaScriptForMainFrameOnly",
        "setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly",
        "setInjectedJavaScriptObject",
        "setJavaScriptCanOpenWindowsAutomatically",
        "setJavaScriptEnabled",
        "setLackPermissionToDownloadMessage",
        "setHasOnOpenWindowEvent",
        "setMediaPlaybackRequiresUserAction",
        "Lcom/facebook/react/bridge/ReadableArray;",
        "setMenuItems",
        "(LAw1;Lcom/facebook/react/bridge/ReadableArray;)V",
        "setSuppressMenuItems",
        "setMessagingEnabled",
        "setMessagingModuleName",
        "",
        "setMinimumFontSize",
        "(LAw1;I)V",
        "setMixedContentMode",
        "setNestedScrollEnabled",
        "setOverScrollMode",
        "setSaveFormDataDisabled",
        "setScalesPageToFit",
        "setSetBuiltInZoomControls",
        "setSetDisplayZoomControls",
        "setSetSupportMultipleWindows",
        "setShowsHorizontalScrollIndicator",
        "setShowsVerticalScrollIndicator",
        "setNewSource",
        "setTextZoom",
        "setThirdPartyCookiesEnabled",
        "setWebviewDebuggingEnabled",
        "setPaymentRequestEnabled",
        "setUserAgent",
        "setAllowingReadAccessToURL",
        "setAllowsBackForwardNavigationGestures",
        "setAllowsInlineMediaPlayback",
        "setAllowsPictureInPictureMediaPlayback",
        "setAllowsAirPlayForMediaPlayback",
        "setAllowsLinkPreview",
        "setAutomaticallyAdjustContentInsets",
        "setAutomaticallyAdjustsScrollIndicatorInsets",
        "setAutoManageStatusBarEnabled",
        "setBounces",
        "setContentInset",
        "setContentInsetAdjustmentBehavior",
        "setContentMode",
        "setDataDetectorTypes",
        "",
        "setDecelerationRate",
        "(LAw1;D)V",
        "setDirectionalLockEnabled",
        "setEnableApplePay",
        "setHideKeyboardAccessoryView",
        "setKeyboardDisplayRequiresUserAction",
        "setPagingEnabled",
        "setPullToRefreshEnabled",
        "setRefreshControlLightMode",
        "setRemoveIosKeyboardObserver",
        "setIndicatorStyle",
        "setScrollEnabled",
        "setSharedCookiesEnabled",
        "setUseSharedProcessPool",
        "setLimitsNavigationsToAppBoundDomains",
        "setTextInteractionEnabled",
        "setHasOnFileDownload",
        "setMediaCapturePermissionGrantType",
        "setFraudulentWebsiteWarningEnabled",
        "goBack",
        "(LAw1;)V",
        "goForward",
        "reload",
        "stopLoading",
        "javascript",
        "injectJavaScript",
        "requestFocus",
        "data",
        "postMessage",
        "url",
        "loadUrl",
        "clearFormData",
        "includeDiskFiles",
        "clearCache",
        "clearHistory",
        "reactContext",
        "addEventEmitters",
        "(LS92;LAw1;)V",
        "",
        "",
        "getExportedCustomDirectEventTypeConstants",
        "()Ljava/util/Map;",
        "onAfterUpdateTransaction",
        "onDropViewInstance",
        "setupWebChromeClient",
        "(Lpw1;)V",
        "viewWrapper",
        "setUserAgentString",
        "getDownloadingMessageOrDefault",
        "getLackPermissionToDownloadMessageOrDefault",
        "source",
        "loadSource",
        "TAG",
        "Ljava/lang/String;",
        "mDelegate",
        "LUn2;",
        "Lqw1;",
        "mWebViewConfig",
        "Lqw1;",
        "mAllowsFullscreenVideo",
        "Z",
        "mAllowsProtectedMedia",
        "mDownloadingMessage",
        "mLackPermissionToDownloadMessage",
        "mHasOnOpenWindowEvent",
        "mPendingSource",
        "Lcom/facebook/react/bridge/ReadableMap;",
        "mUserAgent",
        "mUserAgentWithApplicationName",
        "Companion",
        "sw1",
        "react-native-webview_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime LxA1;
    name = "RNCWebView"
.end annotation


# static fields
.field private static final BLANK_URL:Ljava/lang/String; = "about:blank"

.field public static final Companion:Lsw1;

.field private static final DEFAULT_DOWNLOADING_MESSAGE:Ljava/lang/String; = "Downloading"

.field private static final DEFAULT_LACK_PERMISSION_TO_DOWNLOAD_MESSAGE:Ljava/lang/String; = "Cannot download files as permission was denied. Please provide permission to write to storage, in order to download files."

.field private static final HTML_ENCODING:Ljava/lang/String; = "UTF-8"

.field private static final HTML_MIME_TYPE:Ljava/lang/String; = "text/html"

.field private static final HTTP_METHOD_POST:Ljava/lang/String; = "POST"

.field public static final NAME:Ljava/lang/String; = "RNCWebView"


# instance fields
.field private final TAG:Ljava/lang/String;

.field private mAllowsFullscreenVideo:Z

.field private mAllowsProtectedMedia:Z

.field private final mDelegate:LUn2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUn2;"
        }
    .end annotation
.end field

.field private mDownloadingMessage:Ljava/lang/String;

.field private mHasOnOpenWindowEvent:Z

.field private mLackPermissionToDownloadMessage:Ljava/lang/String;

.field private mPendingSource:Lcom/facebook/react/bridge/ReadableMap;

.field private mUserAgent:Ljava/lang/String;

.field private mUserAgentWithApplicationName:Ljava/lang/String;

.field private mWebViewConfig:Lqw1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lsw1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->Companion:Lsw1;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/facebook/react/uimanager/ViewGroupManager;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const-string v0, "RNCWebViewManager"

    iput-object v0, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->TAG:Ljava/lang/String;

    new-instance v0, Ln9;

    const/16 v1, 0xa

    invoke-direct {v0, p0, v1}, Ln9;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;I)V

    iput-object v0, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mDelegate:LUn2;

    new-instance v0, LmV0;

    const/16 v1, 0x17

    invoke-direct {v0, v1}, LmV0;-><init>(I)V

    iput-object v0, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mWebViewConfig:Lqw1;

    return-void
.end method

.method public static synthetic a(Lpw1;Lcom/reactnativecommunity/webview/RNCWebViewManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 0

    invoke-static/range {p0 .. p7}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->createViewInstance$lambda$1(Lpw1;Lcom/reactnativecommunity/webview/RNCWebViewManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    return-void
.end method

.method private static final createViewInstance$lambda$1(Lpw1;Lcom/reactnativecommunity/webview/RNCWebViewManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 6

    invoke-virtual {p0}, Lpw1;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p0

    const-class p6, Lcom/reactnativecommunity/webview/RNCWebViewModule;

    invoke-virtual {p0, p6}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object p0

    check-cast p0, Lcom/reactnativecommunity/webview/RNCWebViewModule;

    if-nez p0, :cond_0

    goto/16 :goto_5

    :cond_0
    :try_start_0
    new-instance p6, Landroid/app/DownloadManager$Request;

    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p7

    invoke-direct {p6, p7}, Landroid/app/DownloadManager$Request;-><init>(Landroid/net/Uri;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_3

    sget-object p7, Lpi2;->a:Ljava/util/regex/Pattern;

    const/4 p7, 0x1

    const/16 v0, 0x2f

    const/4 v1, 0x0

    if-eqz p4, :cond_4

    :try_start_1
    sget-object v2, Lpi2;->a:Ljava/util/regex/Pattern;

    invoke-virtual {v2, p4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p4

    invoke-virtual {p4}, Ljava/util/regex/Matcher;->find()Z

    move-result v2

    if-eqz v2, :cond_3

    const/4 v2, 0x3

    invoke-virtual {p4, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_2

    const/4 v3, 0x4

    invoke-virtual {p4, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v4
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    if-eqz v4, :cond_2

    :try_start_2
    invoke-virtual {p4, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p4, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_1

    const-string v2, "UTF-8"

    goto :goto_0

    :cond_1
    invoke-virtual {p4, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v2

    :goto_0
    invoke-static {v3, v2}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4
    :try_end_2
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_1

    :catch_0
    :cond_2
    const/4 v2, 0x2

    :try_start_3
    invoke-virtual {p4, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p4
    :try_end_3
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_1

    :catch_1
    :cond_3
    move-object p4, v1

    :goto_1
    if-eqz p4, :cond_5

    invoke-virtual {p4, v0}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v2

    add-int/2addr v2, p7

    if-lez v2, :cond_5

    invoke-virtual {p4, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p4

    goto :goto_2

    :cond_4
    move-object p4, v1

    :cond_5
    :goto_2
    const/4 v2, 0x0

    if-nez p4, :cond_7

    invoke-static {p2}, Landroid/net/Uri;->decode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_7

    const/16 v4, 0x3f

    invoke-virtual {v3, v4}, Ljava/lang/String;->indexOf(I)I

    move-result v4

    if-lez v4, :cond_6

    invoke-virtual {v3, v2, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    :cond_6
    const-string v4, "/"

    invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_7

    invoke-virtual {v3, v0}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v0

    add-int/2addr v0, p7

    if-lez v0, :cond_7

    invoke-virtual {v3, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p4

    :cond_7
    if-nez p4, :cond_8

    const-string p4, "downloadfile"

    :cond_8
    const/16 v0, 0x2e

    invoke-virtual {p4, v0}, Ljava/lang/String;->indexOf(I)I

    move-result v3

    const-string v4, "."

    if-gez v3, :cond_c

    if-eqz p5, :cond_9

    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    move-result-object v0

    invoke-virtual {v0, p5}, Landroid/webkit/MimeTypeMap;->getExtensionFromMimeType(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_9

    invoke-virtual {v4, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_9
    if-nez v1, :cond_f

    if-eqz p5, :cond_b

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p5, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "text/"

    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_b

    const-string v0, "text/html"

    invoke-virtual {p5, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p5

    if-eqz p5, :cond_a

    const-string v1, ".html"

    goto :goto_3

    :cond_a
    const-string v1, ".txt"

    goto :goto_3

    :cond_b
    const-string v1, ".bin"

    goto :goto_3

    :cond_c
    if-eqz p5, :cond_d

    invoke-virtual {p4, v0}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v0

    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    move-result-object v5

    add-int/2addr v0, p7

    invoke-virtual {p4, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Landroid/webkit/MimeTypeMap;->getMimeTypeFromExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_d

    invoke-virtual {v0, p5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_d

    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    move-result-object v0

    invoke-virtual {v0, p5}, Landroid/webkit/MimeTypeMap;->getExtensionFromMimeType(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_d

    invoke-virtual {v4, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_d
    if-nez v1, :cond_e

    invoke-virtual {p4, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p5

    move-object v1, p5

    :cond_e
    invoke-virtual {p4, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p4

    :cond_f
    :goto_3
    new-instance p5, Ljava/lang/StringBuilder;

    invoke-direct {p5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p5, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-static {p4}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object p5, Lww1;->a:LcG1;

    const-string v0, "_"

    invoke-virtual {p5, p4, v0}, LcG1;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    const-string p5, "Downloading "

    invoke-virtual {p5, p4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p5

    :try_start_4
    new-instance v0, Ljava/net/URL;

    invoke-direct {v0, p2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0}, Ljava/net/URL;->getHost()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "://"

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/webkit/CookieManager;->getCookie(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "Cookie"

    invoke-virtual {p6, v0, p2}, Landroid/app/DownloadManager$Request;->addRequestHeader(Ljava/lang/String;Ljava/lang/String;)Landroid/app/DownloadManager$Request;
    :try_end_4
    .catch Ljava/net/MalformedURLException; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_4

    :catch_2
    move-exception p2

    iget-object v0, p1, Lcom/reactnativecommunity/webview/RNCWebViewManager;->TAG:Ljava/lang/String;

    const-string v1, "Error getting cookie for DownloadManager"

    invoke-static {v0, v1, p2}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_4
    const-string p2, "User-Agent"

    invoke-virtual {p6, p2, p3}, Landroid/app/DownloadManager$Request;->addRequestHeader(Ljava/lang/String;Ljava/lang/String;)Landroid/app/DownloadManager$Request;

    invoke-virtual {p6, p4}, Landroid/app/DownloadManager$Request;->setTitle(Ljava/lang/CharSequence;)Landroid/app/DownloadManager$Request;

    invoke-virtual {p6, p5}, Landroid/app/DownloadManager$Request;->setDescription(Ljava/lang/CharSequence;)Landroid/app/DownloadManager$Request;

    invoke-virtual {p6}, Landroid/app/DownloadManager$Request;->allowScanningByMediaScanner()V

    invoke-virtual {p6, p7}, Landroid/app/DownloadManager$Request;->setNotificationVisibility(I)Landroid/app/DownloadManager$Request;

    sget-object p2, Landroid/os/Environment;->DIRECTORY_DOWNLOADS:Ljava/lang/String;

    invoke-virtual {p6, p2, p4}, Landroid/app/DownloadManager$Request;->setDestinationInExternalPublicDir(Ljava/lang/String;Ljava/lang/String;)Landroid/app/DownloadManager$Request;

    invoke-virtual {p0, p6}, Lcom/reactnativecommunity/webview/RNCWebViewModule;->setDownloadRequest(Landroid/app/DownloadManager$Request;)V

    invoke-direct {p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->getDownloadingMessageOrDefault()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->getLackPermissionToDownloadMessageOrDefault()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p0, p2, p3}, Lcom/reactnativecommunity/webview/RNCWebViewModule;->grantFileDownloaderPermissions(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_10

    invoke-direct {p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->getDownloadingMessageOrDefault()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/reactnativecommunity/webview/RNCWebViewModule;->downloadFile(Ljava/lang/String;)V

    :cond_10
    :goto_5
    return-void

    :catch_3
    move-exception p0

    iget-object p1, p1, Lcom/reactnativecommunity/webview/RNCWebViewManager;->TAG:Ljava/lang/String;

    const-string p2, "Unsupported URI, aborting download"

    invoke-static {p1, p2, p0}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void
.end method

.method private final getDownloadingMessageOrDefault()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mDownloadingMessage:Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, "Downloading"

    :cond_0
    return-object v0
.end method

.method private final getLackPermissionToDownloadMessageOrDefault()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mLackPermissionToDownloadMessage:Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, "Cannot download files as permission was denied. Please provide permission to write to storage, in order to download files."

    :cond_0
    return-object v0
.end method

.method private final loadSource(LAw1;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 8

    const-string v0, "getBytes(...)"

    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object v1

    if-eqz p2, :cond_a

    const-string p1, "html"

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    const-string v3, ""

    if-eqz v2, :cond_1

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "baseUrl"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :cond_0
    move-object v2, v3

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    const-string v5, "UTF-8"

    const/4 v6, 0x0

    const-string v4, "text/html"

    move-object v3, p1

    invoke-virtual/range {v1 .. v6}, Landroid/webkit/WebView;->loadDataWithBaseURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1
    const-string p1, "uri"

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1}, Landroid/webkit/WebView;->getUrl()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    return-void

    :cond_2
    const-string v2, "method"

    invoke-interface {p2, v2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-interface {p2, v2}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v4, "POST"

    const/4 v5, 0x1

    invoke-static {v2, v4, v5}, LE12;->m0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_5

    const-string v2, "body"

    invoke-interface {p2, v2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {p2, v2}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    :try_start_0
    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    const-string v2, "UTF-8"

    invoke-static {v2}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v2

    const-string v3, "forName(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v2

    invoke-static {v2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object v2, Lfw;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p2, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v2

    invoke-static {v2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    const/4 v2, 0x0

    :goto_0
    if-nez v2, :cond_4

    const/4 p2, 0x0

    new-array v2, p2, [B

    :cond_4
    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1, p1, v2}, Landroid/webkit/WebView;->postUrl(Ljava/lang/String;[B)V

    return-void

    :cond_5
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v2, "headers"

    invoke-interface {p2, v2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_9

    invoke-interface {p2, v2}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p2

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableArray;->toArrayList()Ljava/util/ArrayList;

    move-result-object p2

    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    const-string v2, "iterator(...)"

    invoke-static {p2, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    const-string v4, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>"

    invoke-static {v2, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/util/HashMap;

    const-string v4, "name"

    invoke-virtual {v2, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    if-nez v4, :cond_6

    move-object v4, v3

    :cond_6
    const-string v5, "value"

    invoke-virtual {v2, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_7

    move-object v2, v3

    :cond_7
    sget-object v5, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    const-string v6, "ENGLISH"

    const-string v7, "toLowerCase(...)"

    invoke-static {v5, v6, v4, v5, v7}, LxM;->i(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "user-agent"

    invoke-virtual {v6, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    invoke-virtual {v1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v4

    invoke-virtual {v4, v2}, Landroid/webkit/WebSettings;->setUserAgentString(Ljava/lang/String;)V

    goto :goto_1

    :cond_8
    invoke-interface {v0, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_9
    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1, p1, v0}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;Ljava/util/Map;)V

    return-void

    :cond_a
    const-string p1, "about:blank"

    invoke-virtual {v1, p1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    return-void
.end method

.method private static final mWebViewConfig$lambda$0(Landroid/webkit/WebView;)V
    .locals 0

    return-void
.end method

.method private final setUserAgentString(LAw1;)V
    .locals 1

    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    iget-object v0, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mUserAgent:Ljava/lang/String;

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    iget-object v0, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mUserAgent:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/webkit/WebSettings;->setUserAgentString(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mUserAgentWithApplicationName:Ljava/lang/String;

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    iget-object v0, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mUserAgentWithApplicationName:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/webkit/WebSettings;->setUserAgentString(Ljava/lang/String;)V

    return-void

    :cond_1
    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v0

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Landroid/webkit/WebSettings;->getDefaultUserAgent(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/webkit/WebSettings;->setUserAgentString(Ljava/lang/String;)V

    return-void
.end method

.method private final setupWebChromeClient(Lpw1;)V
    .locals 3

    invoke-virtual {p1}, Lpw1;->getThemedReactContext()LS92;

    move-result-object v0

    iget-object v0, v0, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    iget-boolean v1, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mAllowsFullscreenVideo:Z

    if-eqz v1, :cond_0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Activity;->getRequestedOrientation()I

    move-result v1

    new-instance v2, Luw1;

    invoke-direct {v2, p1, v0, v1}, Luw1;-><init>(Lpw1;Landroid/app/Activity;I)V

    iget-boolean v0, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mAllowsProtectedMedia:Z

    iput-boolean v0, v2, Llw1;->k:Z

    iget-boolean v0, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mHasOnOpenWindowEvent:Z

    iput-boolean v0, v2, Llw1;->l:Z

    invoke-virtual {p1, v2}, Lpw1;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V

    return-void

    :cond_0
    invoke-virtual {p1}, Lpw1;->getWebChromeClient()Landroid/webkit/WebChromeClient;

    move-result-object v0

    check-cast v0, Llw1;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/webkit/WebChromeClient;->onHideCustomView()V

    :cond_1
    new-instance v0, Ltw1;

    invoke-direct {v0, p1}, Llw1;-><init>(Lpw1;)V

    iget-boolean v1, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mAllowsProtectedMedia:Z

    iput-boolean v1, v0, Llw1;->k:Z

    iget-boolean v1, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mHasOnOpenWindowEvent:Z

    iput-boolean v1, v0, Llw1;->l:Z

    invoke-virtual {p1, v0}, Lpw1;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V

    return-void
.end method


# virtual methods
.method public addEventEmitters(LS92;LAw1;)V
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "view"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p2}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    new-instance p2, Lcom/reactnativecommunity/webview/a;

    .line 3
    invoke-direct {p2}, Landroid/webkit/WebViewClient;-><init>()V

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p2, Lcom/reactnativecommunity/webview/a;->a:Z

    const/4 v0, 0x0

    .line 5
    iput-object v0, p2, Lcom/reactnativecommunity/webview/a;->b:LCU1;

    .line 6
    iput-object v0, p2, Lcom/reactnativecommunity/webview/a;->c:Lew1;

    .line 7
    invoke-virtual {p1, p2}, Lpw1;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    return-void
.end method

.method public bridge synthetic addEventEmitters(LS92;Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p2, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->addEventEmitters(LS92;LAw1;)V

    return-void
.end method

.method public clearCache(LAw1;Z)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/webkit/WebView;->clearCache(Z)V

    return-void
.end method

.method public bridge synthetic clearCache(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->clearCache(LAw1;Z)V

    return-void
.end method

.method public clearFormData(LAw1;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->clearFormData()V

    return-void
.end method

.method public bridge synthetic clearFormData(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->clearFormData(LAw1;)V

    return-void
.end method

.method public clearHistory(LAw1;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->clearHistory()V

    return-void
.end method

.method public bridge synthetic clearHistory(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->clearHistory(LAw1;)V

    return-void
.end method

.method public createRNCWebViewInstance(LS92;)Lpw1;
    .locals 3

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lpw1;

    invoke-direct {v0, p1}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    iput-object p1, v0, Lpw1;->d:LK71;

    const/4 v1, 0x0

    iput-boolean v1, v0, Lpw1;->e:Z

    iput-boolean v1, v0, Lpw1;->i:Z

    iput-boolean v1, v0, Lpw1;->k:Z

    iput-boolean v1, v0, Lpw1;->l:Z

    iput-object p1, v0, Lpw1;->p:Ljava/lang/String;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    check-cast p1, LS92;

    iget-object p1, p1, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-class v2, Lcom/reactnativecommunity/webview/RNCWebViewMessagingModule;

    invoke-virtual {p1, v2}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object p1

    check-cast p1, Lcom/reactnativecommunity/webview/RNCWebViewMessagingModule;

    iput-object p1, v0, Lpw1;->g:Lcom/reactnativecommunity/webview/RNCWebViewMessagingModule;

    new-instance p1, LCU1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-boolean v1, p1, LCU1;->a:Z

    iput-object p1, v0, Lpw1;->m:LCU1;

    return-object v0
.end method

.method public createViewInstance(LS92;)LAw1;
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0, p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->createRNCWebViewInstance(LS92;)Lpw1;

    move-result-object v0

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->createViewInstance(LS92;Lpw1;)LAw1;

    move-result-object p1

    return-object p1
.end method

.method public final createViewInstance(LS92;Lpw1;)LAw1;
    .locals 3

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "webView"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setupWebChromeClient(Lpw1;)V

    .line 5
    invoke-virtual {p1, p2}, LS92;->addLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    .line 6
    iget-object v0, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mWebViewConfig:Lqw1;

    check-cast v0, LmV0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mWebViewConfig$lambda$0(Landroid/webkit/WebView;)V

    .line 7
    invoke-virtual {p2}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v0

    const-string v1, "getSettings(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setBuiltInZoomControls(Z)V

    const/4 v2, 0x0

    .line 9
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setDisplayZoomControls(Z)V

    .line 10
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    .line 11
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setSupportMultipleWindows(Z)V

    .line 12
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setAllowFileAccess(Z)V

    .line 13
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setAllowContentAccess(Z)V

    .line 14
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setAllowFileAccessFromFileURLs(Z)V

    .line 15
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setAllowUniversalAccessFromFileURLs(Z)V

    .line 16
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setMixedContentMode(I)V

    .line 17
    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    const/4 v1, -0x1

    invoke-direct {v0, v1, v1}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {p2, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 18
    new-instance v0, Lrw1;

    invoke-direct {v0, p2, p0}, Lrw1;-><init>(Lpw1;Lcom/reactnativecommunity/webview/RNCWebViewManager;)V

    invoke-virtual {p2, v0}, Landroid/webkit/WebView;->setDownloadListener(Landroid/webkit/DownloadListener;)V

    .line 19
    new-instance v0, LAw1;

    invoke-direct {v0, p1, p2}, LAw1;-><init>(LS92;Lpw1;)V

    return-object v0
.end method

.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->createViewInstance(LS92;)LAw1;

    move-result-object p1

    return-object p1
.end method

.method public getDelegate()LUn2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUn2;"
        }
    .end annotation

    iget-object v0, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mDelegate:LUn2;

    return-object v0
.end method

.method public getExportedCustomDirectEventTypeConstants()Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    invoke-super {p0}, Lcom/facebook/react/uimanager/BaseViewManager;->getExportedCustomDirectEventTypeConstants()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    :cond_0
    const-string v1, "onLoadingStart"

    const-string v2, "registrationName"

    invoke-static {v2, v1}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v1

    const-string v3, "topLoadingStart"

    invoke-interface {v0, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "onLoadingFinish"

    invoke-static {v2, v1}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v1

    const-string v3, "topLoadingFinish"

    invoke-interface {v0, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "onLoadingError"

    invoke-static {v2, v1}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v1

    const-string v3, "topLoadingError"

    invoke-interface {v0, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "onLoadingSubResourceError"

    invoke-static {v2, v1}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v1

    const-string v3, "topLoadingSubResourceError"

    invoke-interface {v0, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "onMessage"

    invoke-static {v2, v1}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v1

    const-string v3, "topMessage"

    invoke-interface {v0, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "onLoadingProgress"

    invoke-static {v2, v1}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v1

    const-string v3, "topLoadingProgress"

    invoke-interface {v0, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "onShouldStartLoadWithRequest"

    invoke-static {v2, v1}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v1

    const-string v3, "topShouldStartLoadWithRequest"

    invoke-interface {v0, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, LvN1;->a:Lwg1;

    sget-object v3, LvN1;->d:LvN1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, Lwg1;->g(LvN1;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "onScroll"

    invoke-static {v2, v3}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v3

    invoke-interface {v0, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "onHttpError"

    invoke-static {v2, v1}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v1

    const-string v3, "topHttpError"

    invoke-interface {v0, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "onRenderProcessGone"

    invoke-static {v2, v1}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v1

    const-string v3, "topRenderProcessGone"

    invoke-interface {v0, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "onCustomMenuSelection"

    invoke-static {v2, v1}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v1

    const-string v3, "topCustomMenuSelection"

    invoke-interface {v0, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "onOpenWindow"

    invoke-static {v2, v1}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v1

    const-string v2, "topOpenWindow"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "RNCWebView"

    return-object v0
.end method

.method public goBack(LAw1;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->goBack()V

    return-void
.end method

.method public bridge synthetic goBack(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->goBack(LAw1;)V

    return-void
.end method

.method public goForward(LAw1;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->goForward()V

    return-void
.end method

.method public bridge synthetic goForward(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->goForward(LAw1;)V

    return-void
.end method

.method public injectJavaScript(LAw1;Ljava/lang/String;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javascript"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    const/4 v0, 0x0

    .line 3
    invoke-virtual {p1, p2, v0}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    return-void
.end method

.method public bridge synthetic injectJavaScript(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->injectJavaScript(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public loadUrl(LAw1;Ljava/lang/String;)V
    .locals 2

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "url"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    .line 3
    iget-object v0, p1, Lpw1;->m:LCU1;

    const/4 v1, 0x0

    .line 4
    iput-boolean v1, v0, LCU1;->a:Z

    .line 5
    invoke-virtual {p1, p2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic loadUrl(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->loadUrl(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public onAfterUpdateTransaction(LAw1;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/BaseViewManager;->onAfterUpdateTransaction(Landroid/view/View;)V

    .line 3
    iget-object v0, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mPendingSource:Lcom/facebook/react/bridge/ReadableMap;

    if-eqz v0, :cond_0

    .line 4
    invoke-direct {p0, p1, v0}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->loadSource(LAw1;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_0
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mPendingSource:Lcom/facebook/react/bridge/ReadableMap;

    return-void
.end method

.method public bridge synthetic onAfterUpdateTransaction(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->onAfterUpdateTransaction(LAw1;)V

    return-void
.end method

.method public onDropViewInstance(LAw1;)V
    .locals 2

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Lpw1;->getThemedReactContext()LS92;

    move-result-object v1

    invoke-virtual {v1, v0}, LS92;->removeLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lpw1;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 5
    invoke-virtual {v0}, Lpw1;->destroy()V

    .line 6
    iput-object v1, v0, Lpw1;->o:Landroid/webkit/WebChromeClient;

    .line 7
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/BaseViewManager;->onDropViewInstance(Landroid/view/View;)V

    return-void
.end method

.method public bridge synthetic onDropViewInstance(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->onDropViewInstance(LAw1;)V

    return-void
.end method

.method public postMessage(LAw1;Ljava/lang/String;)V
    .locals 3

    const-string v0, "(function () {var event;var data = "

    const-string v1, "view"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "data"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 3
    invoke-virtual {v2, v1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 4
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    .line 5
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ";try {event = new MessageEvent(\'message\', data);} catch (e) {event = document.createEvent(\'MessageEvent\');event.initMessageEvent(\'message\', true, true, data.data, data.origin, data.lastEventId, data.source);}document.dispatchEvent(event);})();"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, p2, v0}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 7
    new-instance p2, Ljava/lang/RuntimeException;

    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw p2
.end method

.method public bridge synthetic postMessage(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->postMessage(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public reload(LAw1;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->reload()V

    return-void
.end method

.method public bridge synthetic reload(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->reload(LAw1;)V

    return-void
.end method

.method public bridge synthetic removeAllViews(Landroid/view/View;)V
    .locals 0

    invoke-super {p0, p1}, Lqp0;->removeAllViews(Landroid/view/View;)V

    return-void
.end method

.method public requestFocus(LAw1;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    return-void
.end method

.method public bridge synthetic requestFocus(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->requestFocus(LAw1;)V

    return-void
.end method

.method public setAllowFileAccess(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "allowFileAccess"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setAllowFileAccess(Z)V

    return-void
.end method

.method public bridge synthetic setAllowFileAccess(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setAllowFileAccess(LAw1;Z)V

    return-void
.end method

.method public setAllowFileAccessFromFileURLs(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "allowFileAccessFromFileURLs"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setAllowFileAccessFromFileURLs(Z)V

    return-void
.end method

.method public bridge synthetic setAllowFileAccessFromFileURLs(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setAllowFileAccessFromFileURLs(LAw1;Z)V

    return-void
.end method

.method public setAllowUniversalAccessFromFileURLs(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "allowUniversalAccessFromFileURLs"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setAllowUniversalAccessFromFileURLs(Z)V

    return-void
.end method

.method public bridge synthetic setAllowUniversalAccessFromFileURLs(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setAllowUniversalAccessFromFileURLs(LAw1;Z)V

    return-void
.end method

.method public setAllowingReadAccessToURL(LAw1;Ljava/lang/String;)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setAllowingReadAccessToURL(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setAllowingReadAccessToURL(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public setAllowsAirPlayForMediaPlayback(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setAllowsAirPlayForMediaPlayback(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setAllowsAirPlayForMediaPlayback(LAw1;Z)V

    return-void
.end method

.method public setAllowsBackForwardNavigationGestures(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setAllowsBackForwardNavigationGestures(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setAllowsBackForwardNavigationGestures(LAw1;Z)V

    return-void
.end method

.method public setAllowsFullscreenVideo(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "allowsFullscreenVideo"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iput-boolean p2, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mAllowsFullscreenVideo:Z

    .line 3
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setupWebChromeClient(Lpw1;)V

    return-void
.end method

.method public bridge synthetic setAllowsFullscreenVideo(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setAllowsFullscreenVideo(LAw1;Z)V

    return-void
.end method

.method public setAllowsInlineMediaPlayback(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setAllowsInlineMediaPlayback(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setAllowsInlineMediaPlayback(LAw1;Z)V

    return-void
.end method

.method public setAllowsLinkPreview(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setAllowsLinkPreview(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setAllowsLinkPreview(LAw1;Z)V

    return-void
.end method

.method public setAllowsPictureInPictureMediaPlayback(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setAllowsPictureInPictureMediaPlayback(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setAllowsPictureInPictureMediaPlayback(LAw1;Z)V

    return-void
.end method

.method public setAllowsProtectedMedia(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "allowsProtectedMedia"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iput-boolean p2, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mAllowsProtectedMedia:Z

    .line 3
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Lpw1;->getWebChromeClient()Landroid/webkit/WebChromeClient;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 4
    instance-of v0, p1, Llw1;

    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Llw1;

    .line 6
    iput-boolean p2, p1, Llw1;->k:Z

    :cond_0
    return-void
.end method

.method public bridge synthetic setAllowsProtectedMedia(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setAllowsProtectedMedia(LAw1;Z)V

    return-void
.end method

.method public setAndroidLayerType(LAw1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "androidLayerType"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    const-string v0, "hardware"

    invoke-static {p2, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p2, 0x2

    goto :goto_0

    .line 3
    :cond_0
    const-string v0, "software"

    invoke-static {p2, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    const/4 p2, 0x1

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    .line 4
    :goto_0
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    return-void
.end method

.method public bridge synthetic setAndroidLayerType(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setAndroidLayerType(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public setApplicationNameForUserAgent(LAw1;Ljava/lang/String;)V
    .locals 2
    .annotation runtime LwB1;
        name = "applicationNameForUserAgent"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/webkit/WebSettings;->getDefaultUserAgent(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    .line 3
    const-string v1, " "

    .line 4
    invoke-static {v0, v1, p2}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 5
    iput-object p2, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mUserAgentWithApplicationName:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    .line 6
    iput-object p2, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mUserAgentWithApplicationName:Ljava/lang/String;

    .line 7
    :goto_0
    invoke-direct {p0, p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setUserAgentString(LAw1;)V

    return-void
.end method

.method public bridge synthetic setApplicationNameForUserAgent(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setApplicationNameForUserAgent(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public setAutoManageStatusBarEnabled(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setAutoManageStatusBarEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setAutoManageStatusBarEnabled(LAw1;Z)V

    return-void
.end method

.method public setAutomaticallyAdjustContentInsets(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setAutomaticallyAdjustContentInsets(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setAutomaticallyAdjustContentInsets(LAw1;Z)V

    return-void
.end method

.method public setAutomaticallyAdjustsScrollIndicatorInsets(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setAutomaticallyAdjustsScrollIndicatorInsets(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setAutomaticallyAdjustsScrollIndicatorInsets(LAw1;Z)V

    return-void
.end method

.method public setBasicAuthCredential(LAw1;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 3
    .annotation runtime LwB1;
        name = "basicAuthCredential"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    .line 2
    const-string v0, "username"

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v1, "password"

    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 3
    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 4
    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 5
    new-instance v1, Lew1;

    .line 6
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object v0, v1, Lew1;->a:Ljava/lang/String;

    .line 8
    iput-object p2, v1, Lew1;->b:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 9
    :goto_0
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1, v1}, Lpw1;->setBasicAuthCredential(Lew1;)V

    return-void
.end method

.method public bridge synthetic setBasicAuthCredential(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setBasicAuthCredential(LAw1;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public setBounces(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setBounces(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setBounces(LAw1;Z)V

    return-void
.end method

.method public setCacheEnabled(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "cacheEnabled"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    if-eqz p2, :cond_0

    const/4 p2, -0x1

    goto :goto_0

    :cond_0
    const/4 p2, 0x2

    :goto_0
    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setCacheMode(I)V

    return-void
.end method

.method public bridge synthetic setCacheEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setCacheEnabled(LAw1;Z)V

    return-void
.end method

.method public setCacheMode(LAw1;Ljava/lang/String;)V
    .locals 2
    .annotation runtime LwB1;
        name = "cacheMode"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    const/4 v0, -0x1

    if-eqz p2, :cond_3

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "LOAD_CACHE_ONLY"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x3

    goto :goto_0

    :sswitch_1
    const-string v1, "LOAD_CACHE_ELSE_NETWORK"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x1

    goto :goto_0

    :sswitch_2
    const-string v1, "LOAD_DEFAULT"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    goto :goto_0

    :sswitch_3
    const-string v1, "LOAD_NO_CACHE"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    goto :goto_0

    :cond_2
    const/4 v0, 0x2

    :cond_3
    :goto_0
    invoke-virtual {p1, v0}, Landroid/webkit/WebSettings;->setCacheMode(I)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x7abc5963 -> :sswitch_3
        -0x486d8038 -> :sswitch_2
        -0x34165142 -> :sswitch_1
        0x5c4e1362 -> :sswitch_0
    .end sparse-switch
.end method

.method public bridge synthetic setCacheMode(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setCacheMode(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public setContentInset(LAw1;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setContentInset(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setContentInset(LAw1;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public setContentInsetAdjustmentBehavior(LAw1;Ljava/lang/String;)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setContentInsetAdjustmentBehavior(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setContentInsetAdjustmentBehavior(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public setContentMode(LAw1;Ljava/lang/String;)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setContentMode(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setContentMode(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public setDataDetectorTypes(LAw1;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setDataDetectorTypes(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setDataDetectorTypes(LAw1;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public setDecelerationRate(LAw1;D)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setDecelerationRate(Landroid/view/View;D)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2, p3}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setDecelerationRate(LAw1;D)V

    return-void
.end method

.method public setDirectionalLockEnabled(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setDirectionalLockEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setDirectionalLockEnabled(LAw1;Z)V

    return-void
.end method

.method public setDomStorageEnabled(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "domStorageEnabled"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    return-void
.end method

.method public bridge synthetic setDomStorageEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setDomStorageEnabled(LAw1;Z)V

    return-void
.end method

.method public setDownloadingMessage(LAw1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "downloadingMessage"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iput-object p2, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mDownloadingMessage:Ljava/lang/String;

    return-void
.end method

.method public bridge synthetic setDownloadingMessage(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setDownloadingMessage(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public setEnableApplePay(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setEnableApplePay(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setEnableApplePay(LAw1;Z)V

    return-void
.end method

.method public setForceDarkOn(LAw1;Z)V
    .locals 4
    .annotation runtime LwB1;
        name = "forceDarkOn"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    .line 3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-le v0, v1, :cond_5

    .line 4
    const-string v0, "FORCE_DARK"

    invoke-static {v0}, LOr2;->b(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    if-eqz p2, :cond_0

    const/4 v0, 0x2

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 5
    :goto_0
    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v1

    .line 6
    sget-object v2, LRr2;->f:LEe;

    .line 7
    invoke-virtual {v2}, LEe;->a()Z

    move-result v3

    if-eqz v3, :cond_1

    .line 8
    invoke-static {v1, v0}, Lb8;->r(Landroid/webkit/WebSettings;I)V

    goto :goto_1

    .line 9
    :cond_1
    invoke-virtual {v2}, LFe;->b()Z

    move-result v2

    if-eqz v2, :cond_2

    .line 10
    invoke-static {v1}, Lvr2;->a(Landroid/webkit/WebSettings;)LCY1;

    move-result-object v1

    invoke-virtual {v1, v0}, LCY1;->m(I)V

    goto :goto_1

    .line 11
    :cond_2
    invoke-static {}, LRr2;->a()Ljava/lang/UnsupportedOperationException;

    move-result-object p1

    throw p1

    :cond_3
    :goto_1
    if-eqz p2, :cond_5

    .line 12
    const-string p2, "FORCE_DARK_STRATEGY"

    invoke-static {p2}, LOr2;->b(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_5

    .line 13
    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    .line 14
    sget-object p2, LRr2;->g:LEe;

    .line 15
    invoke-virtual {p2}, LFe;->b()Z

    move-result p2

    if-eqz p2, :cond_4

    .line 16
    invoke-static {p1}, Lvr2;->a(Landroid/webkit/WebSettings;)LCY1;

    move-result-object p1

    invoke-virtual {p1}, LCY1;->o()V

    return-void

    .line 17
    :cond_4
    invoke-static {}, LRr2;->a()Ljava/lang/UnsupportedOperationException;

    move-result-object p1

    throw p1

    :cond_5
    return-void
.end method

.method public bridge synthetic setForceDarkOn(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setForceDarkOn(LAw1;Z)V

    return-void
.end method

.method public setFraudulentWebsiteWarningEnabled(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setFraudulentWebsiteWarningEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setFraudulentWebsiteWarningEnabled(LAw1;Z)V

    return-void
.end method

.method public setGeolocationEnabled(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "geolocationEnabled"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setGeolocationEnabled(Z)V

    return-void
.end method

.method public bridge synthetic setGeolocationEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setGeolocationEnabled(LAw1;Z)V

    return-void
.end method

.method public setHasOnFileDownload(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setHasOnFileDownload(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setHasOnFileDownload(LAw1;Z)V

    return-void
.end method

.method public setHasOnOpenWindowEvent(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "hasOnOpenWindowEvent"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iput-boolean p2, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mHasOnOpenWindowEvent:Z

    .line 3
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setupWebChromeClient(Lpw1;)V

    return-void
.end method

.method public bridge synthetic setHasOnOpenWindowEvent(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setHasOnOpenWindowEvent(LAw1;Z)V

    return-void
.end method

.method public setHasOnScroll(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "hasOnScroll"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1, p2}, Lpw1;->setHasScrollEvent(Z)V

    return-void
.end method

.method public bridge synthetic setHasOnScroll(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setHasOnScroll(LAw1;Z)V

    return-void
.end method

.method public setHideKeyboardAccessoryView(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setHideKeyboardAccessoryView(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setHideKeyboardAccessoryView(LAw1;Z)V

    return-void
.end method

.method public setIncognito(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "incognito"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p2, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    .line 3
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    move-result-object p2

    const/4 v0, 0x0

    invoke-virtual {p2, v0}, Landroid/webkit/CookieManager;->removeAllCookies(Landroid/webkit/ValueCallback;)V

    .line 4
    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p2

    const/4 v0, 0x2

    invoke-virtual {p2, v0}, Landroid/webkit/WebSettings;->setCacheMode(I)V

    .line 5
    invoke-virtual {p1}, Landroid/webkit/WebView;->clearHistory()V

    const/4 p2, 0x1

    .line 6
    invoke-virtual {p1, p2}, Landroid/webkit/WebView;->clearCache(Z)V

    .line 7
    invoke-virtual {p1}, Landroid/webkit/WebView;->clearFormData()V

    .line 8
    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p2

    const/4 v0, 0x0

    invoke-virtual {p2, v0}, Landroid/webkit/WebSettings;->setSavePassword(Z)V

    .line 9
    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/webkit/WebSettings;->setSaveFormData(Z)V

    return-void
.end method

.method public bridge synthetic setIncognito(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setIncognito(LAw1;Z)V

    return-void
.end method

.method public setIndicatorStyle(LAw1;Ljava/lang/String;)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setIndicatorStyle(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setIndicatorStyle(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public setInjectedJavaScript(LAw1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "injectedJavaScript"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    iput-object p2, p1, Lpw1;->a:Ljava/lang/String;

    return-void
.end method

.method public bridge synthetic setInjectedJavaScript(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setInjectedJavaScript(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public setInjectedJavaScriptBeforeContentLoaded(LAw1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "injectedJavaScriptBeforeContentLoaded"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    iput-object p2, p1, Lpw1;->b:Ljava/lang/String;

    return-void
.end method

.method public bridge synthetic setInjectedJavaScriptBeforeContentLoaded(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setInjectedJavaScriptBeforeContentLoaded(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(LAw1;Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "injectedJavaScriptBeforeContentLoadedForMainFrameOnly"
    .end annotation

    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public bridge synthetic setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(LAw1;Z)V

    return-void
.end method

.method public setInjectedJavaScriptForMainFrameOnly(LAw1;Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "injectedJavaScriptForMainFrameOnly"
    .end annotation

    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public bridge synthetic setInjectedJavaScriptForMainFrameOnly(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setInjectedJavaScriptForMainFrameOnly(LAw1;Z)V

    return-void
.end method

.method public setInjectedJavaScriptObject(LAw1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "injectedJavaScriptObject"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1, p2}, Lpw1;->setInjectedJavaScriptObject(Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setInjectedJavaScriptObject(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setInjectedJavaScriptObject(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public setJavaScriptCanOpenWindowsAutomatically(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "javaScriptCanOpenWindowsAutomatically"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setJavaScriptCanOpenWindowsAutomatically(Z)V

    return-void
.end method

.method public bridge synthetic setJavaScriptCanOpenWindowsAutomatically(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setJavaScriptCanOpenWindowsAutomatically(LAw1;Z)V

    return-void
.end method

.method public setJavaScriptEnabled(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "javaScriptEnabled"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    return-void
.end method

.method public bridge synthetic setJavaScriptEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setJavaScriptEnabled(LAw1;Z)V

    return-void
.end method

.method public setKeyboardDisplayRequiresUserAction(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setKeyboardDisplayRequiresUserAction(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setKeyboardDisplayRequiresUserAction(LAw1;Z)V

    return-void
.end method

.method public setLackPermissionToDownloadMessage(LAw1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "lackPermissionToDownloadMessage"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iput-object p2, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mLackPermissionToDownloadMessage:Ljava/lang/String;

    return-void
.end method

.method public bridge synthetic setLackPermissionToDownloadMessage(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setLackPermissionToDownloadMessage(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public setLimitsNavigationsToAppBoundDomains(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setLimitsNavigationsToAppBoundDomains(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setLimitsNavigationsToAppBoundDomains(LAw1;Z)V

    return-void
.end method

.method public setMediaCapturePermissionGrantType(LAw1;Ljava/lang/String;)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setMediaCapturePermissionGrantType(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setMediaCapturePermissionGrantType(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public setMediaPlaybackRequiresUserAction(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "mediaPlaybackRequiresUserAction"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setMediaPlaybackRequiresUserGesture(Z)V

    return-void
.end method

.method public bridge synthetic setMediaPlaybackRequiresUserAction(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setMediaPlaybackRequiresUserAction(LAw1;Z)V

    return-void
.end method

.method public setMenuItems(LAw1;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1
    .annotation runtime LwB1;
        name = "menuItems"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p2, :cond_0

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Lpw1;->setMenuCustomItems(Ljava/util/List;)V

    return-void

    .line 3
    :cond_0
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableArray;->toArrayList()Ljava/util/ArrayList;

    move-result-object p2

    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.String>>"

    invoke-static {p2, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lpw1;->setMenuCustomItems(Ljava/util/List;)V

    return-void
.end method

.method public bridge synthetic setMenuItems(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setMenuItems(LAw1;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public setMessagingEnabled(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "messagingEnabled"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1, p2}, Lpw1;->setMessagingEnabled(Z)V

    return-void
.end method

.method public bridge synthetic setMessagingEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setMessagingEnabled(LAw1;Z)V

    return-void
.end method

.method public setMessagingModuleName(LAw1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "messagingModuleName"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    iput-object p2, p1, Lpw1;->f:Ljava/lang/String;

    return-void
.end method

.method public bridge synthetic setMessagingModuleName(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setMessagingModuleName(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public setMinimumFontSize(LAw1;I)V
    .locals 1
    .annotation runtime LwB1;
        name = "minimumFontSize"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setMinimumFontSize(I)V

    return-void
.end method

.method public bridge synthetic setMinimumFontSize(Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setMinimumFontSize(LAw1;I)V

    return-void
.end method

.method public setMixedContentMode(LAw1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "mixedContentMode"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_3

    .line 2
    const-string v0, "never"

    .line 3
    invoke-virtual {v0, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    const-string v0, "always"

    .line 5
    invoke-virtual {v0, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 6
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setMixedContentMode(I)V

    return-void

    .line 7
    :cond_1
    const-string v0, "compatibility"

    .line 8
    invoke-virtual {v0, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_2

    .line 9
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    const/4 p2, 0x2

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setMixedContentMode(I)V

    :cond_2
    return-void

    .line 10
    :cond_3
    :goto_0
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setMixedContentMode(I)V

    return-void
.end method

.method public bridge synthetic setMixedContentMode(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setMixedContentMode(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public setNestedScrollEnabled(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "nestedScrollEnabled"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    iput-boolean p2, p1, Lpw1;->l:Z

    return-void
.end method

.method public bridge synthetic setNestedScrollEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setNestedScrollEnabled(LAw1;Z)V

    return-void
.end method

.method public setNewSource(LAw1;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 1
    .annotation runtime LwB1;
        name = "newSource"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iput-object p2, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mPendingSource:Lcom/facebook/react/bridge/ReadableMap;

    return-void
.end method

.method public bridge synthetic setNewSource(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setNewSource(LAw1;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public setOverScrollMode(LAw1;Ljava/lang/String;)V
    .locals 3
    .annotation runtime LwB1;
        name = "overScrollMode"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    const/4 v0, 0x0

    if-eqz p2, :cond_5

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    const v2, -0x54506df1

    if-eq v1, v2, :cond_4

    const v2, 0x63dca8c

    if-eq v1, v2, :cond_2

    const v2, 0x38b73479

    if-eq v1, v2, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "content"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x1

    goto :goto_0

    :cond_2
    const-string v1, "never"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_3

    goto :goto_0

    :cond_3
    const/4 v0, 0x2

    goto :goto_0

    :cond_4
    const-string v1, "always"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    :cond_5
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setOverScrollMode(I)V

    return-void
.end method

.method public bridge synthetic setOverScrollMode(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setOverScrollMode(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public setPagingEnabled(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setPagingEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setPagingEnabled(LAw1;Z)V

    return-void
.end method

.method public setPaymentRequestEnabled(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "paymentRequestEnabled"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    const-string v0, "PAYMENT_REQUEST"

    invoke-static {v0}, LOr2;->b(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 3
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    .line 4
    sget-object v0, LRr2;->n:LEe;

    .line 5
    invoke-virtual {v0}, LFe;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 6
    invoke-static {p1}, Lvr2;->a(Landroid/webkit/WebSettings;)LCY1;

    move-result-object p1

    invoke-virtual {p1, p2}, LCY1;->p(Z)V

    return-void

    .line 7
    :cond_0
    invoke-static {}, LRr2;->a()Ljava/lang/UnsupportedOperationException;

    move-result-object p1

    throw p1

    :cond_1
    return-void
.end method

.method public bridge synthetic setPaymentRequestEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setPaymentRequestEnabled(LAw1;Z)V

    return-void
.end method

.method public setPullToRefreshEnabled(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setPullToRefreshEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setPullToRefreshEnabled(LAw1;Z)V

    return-void
.end method

.method public setRefreshControlLightMode(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setRefreshControlLightMode(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setRefreshControlLightMode(LAw1;Z)V

    return-void
.end method

.method public setRemoveIosKeyboardObserver(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setRemoveIosKeyboardObserver(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setRemoveIosKeyboardObserver(LAw1;Z)V

    return-void
.end method

.method public setSaveFormDataDisabled(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "saveFormDataDisabled"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    xor-int/lit8 p2, p2, 0x1

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setSaveFormData(Z)V

    return-void
.end method

.method public bridge synthetic setSaveFormDataDisabled(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setSaveFormDataDisabled(LAw1;Z)V

    return-void
.end method

.method public setScalesPageToFit(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "scalesPageToFit"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object v0

    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/webkit/WebSettings;->setLoadWithOverviewMode(Z)V

    .line 3
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setUseWideViewPort(Z)V

    return-void
.end method

.method public bridge synthetic setScalesPageToFit(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setScalesPageToFit(LAw1;Z)V

    return-void
.end method

.method public setScrollEnabled(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setScrollEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setScrollEnabled(LAw1;Z)V

    return-void
.end method

.method public setSetBuiltInZoomControls(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "setBuiltInZoomControls"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setBuiltInZoomControls(Z)V

    return-void
.end method

.method public bridge synthetic setSetBuiltInZoomControls(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setSetBuiltInZoomControls(LAw1;Z)V

    return-void
.end method

.method public setSetDisplayZoomControls(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "setDisplayZoomControls"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setDisplayZoomControls(Z)V

    return-void
.end method

.method public bridge synthetic setSetDisplayZoomControls(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setSetDisplayZoomControls(LAw1;Z)V

    return-void
.end method

.method public setSetSupportMultipleWindows(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "setSupportMultipleWindows"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setSupportMultipleWindows(Z)V

    return-void
.end method

.method public bridge synthetic setSetSupportMultipleWindows(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setSetSupportMultipleWindows(LAw1;Z)V

    return-void
.end method

.method public setSharedCookiesEnabled(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setSharedCookiesEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setSharedCookiesEnabled(LAw1;Z)V

    return-void
.end method

.method public setShowsHorizontalScrollIndicator(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "showsHorizontalScrollIndicator"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/View;->setHorizontalScrollBarEnabled(Z)V

    return-void
.end method

.method public bridge synthetic setShowsHorizontalScrollIndicator(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setShowsHorizontalScrollIndicator(LAw1;Z)V

    return-void
.end method

.method public setShowsVerticalScrollIndicator(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "showsVerticalScrollIndicator"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    return-void
.end method

.method public bridge synthetic setShowsVerticalScrollIndicator(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setShowsVerticalScrollIndicator(LAw1;Z)V

    return-void
.end method

.method public setSuppressMenuItems(LAw1;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0
    .annotation runtime LwB1;
        name = "suppressMenuItems"
    .end annotation

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setSuppressMenuItems(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setSuppressMenuItems(LAw1;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public setTextInteractionEnabled(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setTextInteractionEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setTextInteractionEnabled(LAw1;Z)V

    return-void
.end method

.method public setTextZoom(LAw1;I)V
    .locals 1
    .annotation runtime LwB1;
        name = "textZoom"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/webkit/WebSettings;->setTextZoom(I)V

    return-void
.end method

.method public bridge synthetic setTextZoom(Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setTextZoom(LAw1;I)V

    return-void
.end method

.method public setThirdPartyCookiesEnabled(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "thirdPartyCookiesEnabled"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    move-result-object v0

    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {v0, p1, p2}, Landroid/webkit/CookieManager;->setAcceptThirdPartyCookies(Landroid/webkit/WebView;Z)V

    return-void
.end method

.method public bridge synthetic setThirdPartyCookiesEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setThirdPartyCookiesEnabled(LAw1;Z)V

    return-void
.end method

.method public setUseSharedProcessPool(LAw1;Z)V
    .locals 0

    .line 1
    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setUseSharedProcessPool(Landroid/view/View;Z)V
    .locals 0

    .line 2
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setUseSharedProcessPool(LAw1;Z)V

    return-void
.end method

.method public setUserAgent(LAw1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "userAgent"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iput-object p2, p0, Lcom/reactnativecommunity/webview/RNCWebViewManager;->mUserAgent:Ljava/lang/String;

    .line 3
    invoke-direct {p0, p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setUserAgentString(LAw1;)V

    return-void
.end method

.method public bridge synthetic setUserAgent(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setUserAgent(LAw1;Ljava/lang/String;)V

    return-void
.end method

.method public setWebviewDebuggingEnabled(LAw1;Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "webviewDebuggingEnabled"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p2}, Landroid/webkit/WebView;->setWebContentsDebuggingEnabled(Z)V

    return-void
.end method

.method public bridge synthetic setWebviewDebuggingEnabled(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->setWebviewDebuggingEnabled(LAw1;Z)V

    return-void
.end method

.method public stopLoading(LAw1;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LAw1;->getWebView()Lpw1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->stopLoading()V

    return-void
.end method

.method public bridge synthetic stopLoading(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LAw1;

    invoke-virtual {p0, p1}, Lcom/reactnativecommunity/webview/RNCWebViewManager;->stopLoading(LAw1;)V

    return-void
.end method
