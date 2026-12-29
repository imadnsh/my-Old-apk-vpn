.class public final LFf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:LFf1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LFf1;

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-direct {v0, v1, v1, v2}, LS80;-><init>(III)V

    sput-object v0, LFf1;->d:LFf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 0

    iget p1, p3, LjW1;->n:I

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const-string p1, "Cannot reset when inserting"

    invoke-static {p1}, LgC;->a(Ljava/lang/String;)V

    :goto_0
    invoke-virtual {p3}, LjW1;->G()V

    const/4 p1, 0x0

    iput p1, p3, LjW1;->t:I

    invoke-virtual {p3}, LjW1;->o()I

    move-result p2

    iget p4, p3, LjW1;->h:I

    sub-int/2addr p2, p4

    iput p2, p3, LjW1;->u:I

    iput p1, p3, LjW1;->i:I

    iput p1, p3, LjW1;->j:I

    iput p1, p3, LjW1;->o:I

    return-void
.end method
