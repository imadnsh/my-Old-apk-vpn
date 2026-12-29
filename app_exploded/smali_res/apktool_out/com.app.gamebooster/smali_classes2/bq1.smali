.class public final Lbq1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf11;


# instance fields
.field public a:Ltb;

.field public b:LH;

.field public c:Z

.field public final d:LTs;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LTs;

    invoke-direct {v0, p0}, LTs;-><init>(Lbq1;)V

    iput-object v0, p0, Lbq1;->d:LTs;

    return-void
.end method
