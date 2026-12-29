.class public final Lfc1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LTn0;


# instance fields
.field public final a:LH91;

.field public b:Z


# direct methods
.method public constructor <init>(LH91;)V
    .locals 1

    const-string v0, "notification"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lfc1;->a:LH91;

    return-void
.end method
