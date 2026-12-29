.class public final Ls0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:LHK;

.field public final synthetic c:Z

.field public final synthetic d:Lt0;


# direct methods
.method public constructor <init>(Lt0;ZLHK;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls0;->d:Lt0;

    iput-boolean p2, p0, Ls0;->a:Z

    iput-object p3, p0, Ls0;->b:LHK;

    iput-boolean p4, p0, Ls0;->c:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-boolean v0, p0, Ls0;->a:Z

    iget-object v1, p0, Ls0;->d:Lt0;

    iget-object v2, p0, Ls0;->b:LHK;

    if-eqz v0, :cond_0

    invoke-interface {v2, v1}, LHK;->b(LNJ;)V

    return-void

    :cond_0
    iget-boolean v0, p0, Ls0;->c:Z

    if-eqz v0, :cond_1

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void

    :cond_1
    invoke-interface {v2, v1}, LHK;->c(LNJ;)V

    return-void
.end method
