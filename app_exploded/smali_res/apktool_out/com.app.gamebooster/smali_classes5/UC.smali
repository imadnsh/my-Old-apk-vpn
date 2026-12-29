.class public final LUC;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LvG1;


# instance fields
.field public final a:LSG;


# direct methods
.method public constructor <init>(LSG;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUC;->a:LSG;

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 0

    return-void
.end method

.method public final d()V
    .locals 2

    iget-object v0, p0, LUC;->a:LSG;

    instance-of v1, v0, LzG1;

    if-eqz v1, :cond_0

    check-cast v0, LzG1;

    invoke-virtual {v0}, LzG1;->a()V

    return-void

    :cond_0
    new-instance v1, LTM0;

    invoke-direct {v1}, LTM0;-><init>()V

    invoke-static {v0, v1}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    return-void
.end method

.method public final f()V
    .locals 2

    iget-object v0, p0, LUC;->a:LSG;

    instance-of v1, v0, LzG1;

    if-eqz v1, :cond_0

    check-cast v0, LzG1;

    invoke-virtual {v0}, LzG1;->a()V

    return-void

    :cond_0
    new-instance v1, LTM0;

    invoke-direct {v1}, LTM0;-><init>()V

    invoke-static {v0, v1}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    return-void
.end method
