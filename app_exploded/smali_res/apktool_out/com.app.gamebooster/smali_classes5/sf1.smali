.class public final Lsf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:Lsf1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lsf1;

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-direct {v0, v1, v1, v2}, LS80;-><init>(III)V

    sput-object v0, Lsf1;->d:Lsf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 0

    const/4 p1, 0x0

    invoke-static {p3, p2, p1}, Lbz0;->Q(LjW1;Lyh;I)V

    invoke-virtual {p3}, LjW1;->j()V

    return-void
.end method
