.class public final Ldk0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:Ldk0;


# instance fields
.field public final a:Z

.field public final b:Lbk0;

.field public final c:Lck0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Ldk0;

    sget-object v1, Lbk0;->a:Lbk0;

    sget-object v2, Lck0;->b:Lck0;

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, Ldk0;-><init>(ZLbk0;Lck0;)V

    sput-object v0, Ldk0;->d:Ldk0;

    new-instance v0, Ldk0;

    const/4 v3, 0x1

    invoke-direct {v0, v3, v1, v2}, Ldk0;-><init>(ZLbk0;Lck0;)V

    return-void
.end method

.method public constructor <init>(ZLbk0;Lck0;)V
    .locals 1

    const-string v0, "bytes"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "number"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Ldk0;->a:Z

    iput-object p2, p0, Ldk0;->b:Lbk0;

    iput-object p3, p0, Ldk0;->c:Lck0;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 4

    const-string v0, "HexFormat(\n    upperCase = "

    invoke-static {v0}, Lvk;->p(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-boolean v1, p0, Ldk0;->a:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ",\n    bytes = BytesHexFormat(\n"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ldk0;->b:Lbk0;

    const-string v2, "        "

    invoke-virtual {v1, v0, v2}, Lbk0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;)V

    const/16 v1, 0xa

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string v3, "    ),"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string v3, "    number = NumberHexFormat("

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v3, p0, Ldk0;->c:Lck0;

    invoke-virtual {v3, v0, v2}, Lck0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string v2, "    )"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
