.class public final LRf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:LRf1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LRf1;

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-direct {v0, v1, v1, v2}, LS80;-><init>(III)V

    sput-object v0, LRf1;->d:LRf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 0

    invoke-interface {p2}, Lyh;->o()V

    return-void
.end method
