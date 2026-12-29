.class public final Lmt0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LIm0;


# instance fields
.field public final a:LUn0;

.field public final b:Lbn0;


# direct methods
.method public constructor <init>(LUn0;Lbn0;)V
    .locals 1

    const-string v0, "_notificationsManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_locationManager"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lmt0;->a:LUn0;

    iput-object p2, p0, Lmt0;->b:Lbn0;

    return-void
.end method
