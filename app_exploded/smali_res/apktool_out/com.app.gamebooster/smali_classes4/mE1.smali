.class public final LmE1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LYE;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/String;

.field public final c:LOb;

.field public final d:Z

.field public final e:LVb;

.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/String;LOb;LOb;LTb;Z)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LmE1;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LmE1;->b:Ljava/lang/String;

    .line 3
    iput-object p2, p0, LmE1;->c:LOb;

    .line 4
    iput-object p3, p0, LmE1;->e:LVb;

    .line 5
    iput-object p4, p0, LmE1;->f:Ljava/lang/Object;

    .line 6
    iput-boolean p5, p0, LmE1;->d:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;LVb;LNb;LOb;Z)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LmE1;->a:I

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, LmE1;->b:Ljava/lang/String;

    .line 9
    iput-object p2, p0, LmE1;->e:LVb;

    .line 10
    iput-object p3, p0, LmE1;->f:Ljava/lang/Object;

    .line 11
    iput-object p4, p0, LmE1;->c:LOb;

    .line 12
    iput-boolean p5, p0, LmE1;->d:Z

    return-void
.end method


# virtual methods
.method public final a(LIU0;LuU0;Lym;)LEE;
    .locals 0

    iget p2, p0, LmE1;->a:I

    packed-switch p2, :pswitch_data_0

    new-instance p2, LcH1;

    invoke-direct {p2, p1, p3, p0}, LcH1;-><init>(LIU0;Lym;LmE1;)V

    return-object p2

    :pswitch_0
    new-instance p2, LlE1;

    invoke-direct {p2, p1, p3, p0}, LlE1;-><init>(LIU0;Lym;LmE1;)V

    return-object p2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    iget v0, p0, LmE1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "RectangleShape{position="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LmE1;->e:LVb;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", size="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LmE1;->f:Ljava/lang/Object;

    check-cast v1, LVb;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
