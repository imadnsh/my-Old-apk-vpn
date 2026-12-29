.class public final LgD0;
.super LR81;
.source "SourceFile"


# instance fields
.field public final c:LiD0;

.field public final d:Ljava/lang/String;


# direct methods
.method public constructor <init>(LiD0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LgD0;->c:LiD0;

    invoke-virtual {p1}, LiD0;->N()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LgD0;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final j()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LgD0;->d:Ljava/lang/String;

    return-object v0
.end method
