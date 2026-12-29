.class public final Lhd0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lqd0;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/o;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/o;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhd0;->a:Landroidx/fragment/app/o;

    return-void
.end method


# virtual methods
.method public final a(Landroidx/fragment/app/o;)V
    .locals 1

    iget-object v0, p0, Lhd0;->a:Landroidx/fragment/app/o;

    invoke-virtual {v0, p1}, Landroidx/fragment/app/o;->onAttachFragment(Landroidx/fragment/app/o;)V

    return-void
.end method
