.class public final enum Lpl2;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final synthetic a:[Lpl2;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Lpl2;

    new-instance v1, Ljava/util/UUID;

    const-wide v2, 0x6ba7b8109dad11d1L    # 3.8989119394893286E210

    const-wide v4, -0x7f4bff3fb02bcf38L    # -2.848512417823787E-305

    invoke-direct {v1, v2, v3, v4, v5}, Ljava/util/UUID;-><init>(JJ)V

    const-string v1, "NAMESPACE_DNS"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v1, Lpl2;

    new-instance v2, Ljava/util/UUID;

    const-wide v6, 0x6ba7b8119dad11d1L    # 3.8989144477175837E210

    invoke-direct {v2, v6, v7, v4, v5}, Ljava/util/UUID;-><init>(JJ)V

    const-string v2, "NAMESPACE_URL"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v2, Lpl2;

    new-instance v3, Ljava/util/UUID;

    const-wide v6, 0x6ba7b8129dad11d1L    # 3.898916955945839E210

    invoke-direct {v3, v6, v7, v4, v5}, Ljava/util/UUID;-><init>(JJ)V

    const-string v3, "NAMESPACE_OID"

    const/4 v6, 0x2

    invoke-direct {v2, v3, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v3, Lpl2;

    new-instance v6, Ljava/util/UUID;

    const-wide v7, 0x6ba7b8149dad11d1L    # 3.898921972402349E210

    invoke-direct {v6, v7, v8, v4, v5}, Ljava/util/UUID;-><init>(JJ)V

    const-string v4, "NAMESPACE_X500"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    filled-new-array {v0, v1, v2, v3}, [Lpl2;

    move-result-object v0

    sput-object v0, Lpl2;->a:[Lpl2;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lpl2;
    .locals 1

    const-class v0, Lpl2;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lpl2;

    return-object p0
.end method

.method public static values()[Lpl2;
    .locals 1

    sget-object v0, Lpl2;->a:[Lpl2;

    invoke-virtual {v0}, [Lpl2;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lpl2;

    return-object v0
.end method
