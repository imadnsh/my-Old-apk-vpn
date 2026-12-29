.class public final Landroidx/fragment/app/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPN0;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/o;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/o;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/fragment/app/m;->a:Landroidx/fragment/app/o;

    return-void
.end method


# virtual methods
.method public final onStateChanged(LXN0;LEN0;)V
    .locals 0

    sget-object p1, LEN0;->ON_STOP:LEN0;

    if-ne p2, p1, :cond_0

    iget-object p1, p0, Landroidx/fragment/app/m;->a:Landroidx/fragment/app/o;

    iget-object p1, p1, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->cancelPendingInputEvents()V

    :cond_0
    return-void
.end method
