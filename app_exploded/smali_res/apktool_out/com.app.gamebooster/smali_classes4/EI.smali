.class public final LEI;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Landroid/os/Bundle;

.field public final synthetic g:LFI;


# direct methods
.method public constructor <init>(LFI;IIIIILandroid/os/Bundle;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LEI;->g:LFI;

    iput p2, p0, LEI;->a:I

    iput p3, p0, LEI;->b:I

    iput p4, p0, LEI;->c:I

    iput p5, p0, LEI;->d:I

    iput p6, p0, LEI;->e:I

    iput-object p7, p0, LEI;->f:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget-object v0, p0, LEI;->g:LFI;

    iget-object v1, v0, LFI;->b:LzI;

    iget v6, p0, LEI;->e:I

    iget-object v7, p0, LEI;->f:Landroid/os/Bundle;

    iget v2, p0, LEI;->a:I

    iget v3, p0, LEI;->b:I

    iget v4, p0, LEI;->c:I

    iget v5, p0, LEI;->d:I

    invoke-virtual/range {v1 .. v7}, LzI;->onActivityLayout(IIIIILandroid/os/Bundle;)V

    return-void
.end method
