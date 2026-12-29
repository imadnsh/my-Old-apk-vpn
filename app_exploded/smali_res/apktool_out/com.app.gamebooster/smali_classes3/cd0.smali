.class public abstract Lcd0;
.super Lad0;
.source "SourceFile"


# instance fields
.field public final a:Landroidx/fragment/app/FragmentActivity;

.field public final b:Landroidx/fragment/app/FragmentActivity;

.field public final c:Landroid/os/Handler;

.field public final d:Lnd0;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/FragmentActivity;)V
    .locals 1

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcd0;->a:Landroidx/fragment/app/FragmentActivity;

    iput-object p1, p0, Lcd0;->b:Landroidx/fragment/app/FragmentActivity;

    iput-object v0, p0, Lcd0;->c:Landroid/os/Handler;

    new-instance p1, Lnd0;

    invoke-direct {p1}, Landroidx/fragment/app/x;-><init>()V

    iput-object p1, p0, Lcd0;->d:Lnd0;

    return-void
.end method
