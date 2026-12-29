.class public final LQp0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LpT1;

.field public final b:LsD1;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x40

    sget-object v1, Lcr;->b:Lcr;

    const/4 v2, 0x1

    invoke-static {v2, v0, v1}, LU51;->c(IILcr;)LpT1;

    move-result-object v0

    iput-object v0, p0, LQp0;->a:LpT1;

    new-instance v1, LsD1;

    invoke-direct {v1, v0}, LsD1;-><init>(LpT1;)V

    iput-object v1, p0, LQp0;->b:LsD1;

    return-void
.end method
