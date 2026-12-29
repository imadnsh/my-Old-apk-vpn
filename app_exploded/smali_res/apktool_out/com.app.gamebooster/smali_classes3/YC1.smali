.class public final synthetic LYC1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;


# instance fields
.field public final synthetic a:LZC1;


# direct methods
.method public synthetic constructor <init>(LZC1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LYC1;->a:LZC1;

    return-void
.end method


# virtual methods
.method public final onWindowFocusChanged(Z)V
    .locals 1

    iget-object p1, p0, LYC1;->a:LZC1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LZC1;->i(Z)V

    return-void
.end method
