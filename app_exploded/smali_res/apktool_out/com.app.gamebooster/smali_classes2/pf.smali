.class public final synthetic Lpf;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPF0;


# instance fields
.field public final synthetic a:LP6;


# direct methods
.method public synthetic constructor <init>(LP6;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lpf;->a:LP6;

    return-void
.end method


# virtual methods
.method public final superDispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 1

    iget-object v0, p0, Lpf;->a:LP6;

    invoke-virtual {v0, p1}, LP6;->g(Landroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method
