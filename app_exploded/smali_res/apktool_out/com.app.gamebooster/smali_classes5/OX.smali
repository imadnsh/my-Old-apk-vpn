.class public final synthetic LOX;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AutoCompleteTextView$OnDismissListener;


# instance fields
.field public final synthetic a:LQX;


# direct methods
.method public synthetic constructor <init>(LQX;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LOX;->a:LQX;

    return-void
.end method


# virtual methods
.method public final onDismiss()V
    .locals 4

    const/4 v0, 0x1

    iget-object v1, p0, LOX;->a:LQX;

    iput-boolean v0, v1, LQX;->m:Z

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    iput-wide v2, v1, LQX;->o:J

    const/4 v0, 0x0

    invoke-virtual {v1, v0}, LQX;->t(Z)V

    return-void
.end method
