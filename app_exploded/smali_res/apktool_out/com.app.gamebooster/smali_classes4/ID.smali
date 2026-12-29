.class public final LID;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lte0;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lte0;)V
    .locals 1

    const-string v0, "getter"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LID;->a:Ljava/lang/String;

    iput-object p2, p0, LID;->b:Lte0;

    return-void
.end method
