.class public final LAP;
.super LkM1;
.source "SourceFile"


# static fields
.field public static final c:LAP;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LAP;

    sget v2, LC62;->c:I

    sget v3, LC62;->d:I

    sget-wide v5, LC62;->e:J

    sget-object v4, LC62;->a:Ljava/lang/String;

    invoke-direct {v0}, LKG;-><init>()V

    new-instance v1, LRG;

    invoke-direct/range {v1 .. v6}, LRG;-><init>(IILjava/lang/String;J)V

    iput-object v1, v0, LkM1;->b:LRG;

    sput-object v0, LAP;->c:LAP;

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Dispatchers.Default cannot be closed"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "Dispatchers.Default"

    return-object v0
.end method
