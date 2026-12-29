.class public final LcO0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lty2;

.field public final b:Lty2;

.field public c:Z

.field public d:Lou;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lty2;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, Lty2;-><init>(I)V

    iput-object v0, p0, LcO0;->a:Lty2;

    iput-object v0, p0, LcO0;->b:Lty2;

    return-void
.end method
