.class public final LcT1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LYE;


# instance fields
.field public final a:I

.field public final b:LOb;

.field public final c:LOb;

.field public final d:LOb;

.field public final e:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;ILOb;LOb;LOb;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, LcT1;->a:I

    iput-object p3, p0, LcT1;->b:LOb;

    iput-object p4, p0, LcT1;->c:LOb;

    iput-object p5, p0, LcT1;->d:LOb;

    iput-boolean p6, p0, LcT1;->e:Z

    return-void
.end method


# virtual methods
.method public final a(LIU0;LuU0;Lym;)LEE;
    .locals 0

    new-instance p1, LSe2;

    invoke-direct {p1, p3, p0}, LSe2;-><init>(Lym;LcT1;)V

    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Trim Path: {start: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LcT1;->b:LOb;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", end: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LcT1;->c:LOb;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", offset: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LcT1;->d:LOb;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
