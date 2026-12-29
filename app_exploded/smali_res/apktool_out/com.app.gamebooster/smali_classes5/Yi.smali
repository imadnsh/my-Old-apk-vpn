.class public final LYi;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:J

.field public b:J

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lio/sentry/transport/f;)V
    .locals 1

    const-string v0, "dateProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LYi;->c:Ljava/lang/Object;

    .line 2
    new-instance p1, Ljava/util/LinkedHashMap;

    const/16 v0, 0xa

    invoke-direct {p1, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    iput-object p1, p0, LYi;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;[BJJ)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LYi;->c:Ljava/lang/Object;

    .line 5
    iput-object p2, p0, LYi;->d:Ljava/lang/Object;

    .line 6
    iput-wide p3, p0, LYi;->a:J

    .line 7
    iput-wide p5, p0, LYi;->b:J

    return-void
.end method
