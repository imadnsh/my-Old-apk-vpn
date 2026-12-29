.class public final LOn0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:J

.field public final e:Ljava/lang/String;

.field public final f:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "id"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fullData"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LOn0;->a:I

    iput-object p2, p0, LOn0;->b:Ljava/lang/String;

    iput-object p3, p0, LOn0;->c:Ljava/lang/String;

    iput-wide p4, p0, LOn0;->d:J

    iput-object p6, p0, LOn0;->e:Ljava/lang/String;

    iput-object p7, p0, LOn0;->f:Ljava/lang/String;

    return-void
.end method
